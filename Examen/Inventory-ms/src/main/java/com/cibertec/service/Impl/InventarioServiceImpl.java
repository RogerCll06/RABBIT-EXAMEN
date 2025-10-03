package com.cibertec.service.Impl;

import com.cibertec.dto.DescuentoStockDTO;
import com.cibertec.dto.NotificacionStockDTO;
import com.cibertec.dto.StockResponseDTO;
import com.cibertec.entity.Producto;
import com.cibertec.repository.ProductoRepository;
import com.cibertec.service.InventarioService;
import com.cibertec.service.MessagePublisher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class InventarioServiceImpl implements InventarioService {

    private final ProductoRepository productoRepository;
    private final MessagePublisher messagePublisher;

    @Override
    public Optional<StockResponseDTO> obtenerStock(Long productoId) {
        return productoRepository.findById(productoId)
                .map(producto -> new StockResponseDTO(
                        producto.getId(),
                        producto.getNombre(),
                        producto.getStock(),
                        producto.getPrecio()
                ));
    }
    @Override
    public boolean descontarStock(DescuentoStockDTO dto) {
        Optional<Producto> productoOpt = productoRepository.findById(dto.getProductoId());

        if (productoOpt.isEmpty()) {
            log.warn("Producto no encontrado con ID: {}", dto.getProductoId());
            return false;
        }

        Producto producto = productoOpt.get();

        if (producto.getStock() < dto.getCantidad()) {
            log.warn("Stock insuficiente para producto {}: solicitado={}, disponible={}",
                    producto.getId(), dto.getCantidad(), producto.getStock());
            return false;
        }

        int nuevoStock = producto.getStock() - dto.getCantidad();
        producto.setStock(nuevoStock);
        productoRepository.save(producto);

        // Crear notificación para publicar
        NotificacionStockDTO notificacion = new NotificacionStockDTO(
                producto.getId(),
                producto.getNombre(),
                nuevoStock,
                "Stock actualizado correctamente"
        );

        messagePublisher.publishStockActualizado(notificacion);

        // Si stock es bajo, mandar alerta
        if (nuevoStock < 5) {
            NotificacionStockDTO alerta = new NotificacionStockDTO(
                    producto.getId(),
                    producto.getNombre(),
                    nuevoStock,
                    "¡Alerta! Stock bajo"
            );
            messagePublisher.publishStockBajo(alerta);
        }

        log.info("Stock descontado correctamente para producto {}. Nuevo stock: {}", producto.getId(), nuevoStock);

        return true;
    }

    @Override
    public List<StockResponseDTO> obtenerTodosLosProductos() {
        log.info("📋 Obteniendo lista de todos los productos");
        
        List<StockResponseDTO> productos = productoRepository.findAll()
                .stream()
                .map(producto -> new StockResponseDTO(
                        producto.getId(),
                        producto.getNombre(),
                        producto.getStock(),
                        producto.getPrecio()
                ))
                .collect(Collectors.toList());
        
        log.info("✅ Se encontraron {} productos en el inventario", productos.size());
        return productos;
    }
}
