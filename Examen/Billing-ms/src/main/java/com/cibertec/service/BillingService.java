package com.cibertec.service;

import com.cibertec.clients.InventarioClient;
import com.cibertec.dto.DescuentoStockDTO;
import com.cibertec.dto.NotificacionPagoDTO;
import com.cibertec.dto.StockResponseDTO;
import com.cibertec.events.NotificationSender;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
@RequiredArgsConstructor
@Slf4j
public class BillingService {

    private final InventarioClient inventarioClient;
    private final NotificationSender notificationSender;

    public NotificacionPagoDTO procesarPago(Long productoId, int cantidad) {
        // 1️⃣ Verificar stock con Feign
        Optional<StockResponseDTO> stockOpt = inventarioClient.obtenerStock(productoId);

        if (stockOpt.isEmpty()) {
            log.warn("❌ Producto no encontrado: ID={}", productoId);
            return new NotificacionPagoDTO(
                    false, productoId, "Producto no encontrado", cantidad, 0.0, 
                    "❌ Producto no encontrado"
            );
        }

        StockResponseDTO stock = stockOpt.get();

        if (stock.getStock() < cantidad) {
            log.warn("⚠️ Stock insuficiente para producto {}. Solicitado={}, Disponible={}",
                    productoId, cantidad, stock.getStock());
            return new NotificacionPagoDTO(
                    false, productoId, stock.getNombre(), cantidad, 0.0,
                    "❌ Stock insuficiente"
            );
        }

        // 2️⃣ Simular pago
        double total = stock.getPrecio() * cantidad;
        log.info("💳 Procesando pago de ${} por {} unidades de '{}'", total, cantidad, stock.getNombre());

        // 3️⃣ Descontar stock
        boolean descontado = inventarioClient.descontarStock(
                new DescuentoStockDTO(productoId, cantidad)
        );

        if (!descontado) {
            log.error("❌ Error al descontar stock después del pago");
            return new NotificacionPagoDTO(
                    false, productoId, stock.getNombre(), cantidad, total,
                    "❌ Error al descontar stock"
            );
        }

        // 4️⃣ Crear respuesta exitosa
        NotificacionPagoDTO response = new NotificacionPagoDTO(
                true, productoId, stock.getNombre(), cantidad, total,
                "✅ Pago procesado y stock actualizado"
        );

        // 5️⃣ Enviar notificación por Rabbit
        notificationSender.sendNotificacionPago(response);

        log.info("✅ Proceso completado con éxito para producto {}", productoId);
        return response;
    }
}