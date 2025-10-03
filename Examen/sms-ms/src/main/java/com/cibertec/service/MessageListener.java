package com.cibertec.service;

import com.cibertec.dto.NotificacionPagoDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class MessageListener {

    @RabbitListener(queues = "${rabbitmq.queue.notificacion.name}")
    public void receiveMessage(NotificacionPagoDTO notificacion) {
        log.info("📩 Notificación de pago recibida en NotificationService: {}", notificacion);

        // Simular el "envío" de una notificación (por ejemplo, como si fuera un SMS o email)
        String mensaje = String.format(
                "🔔 Notificación: Producto '%s' (ID: %d), Cantidad: %d, Total Pagado: $%.2f. Mensaje: %s",
                notificacion.getNombreProducto(),
                notificacion.getProductoId(),
                notificacion.getCantidad(),
                notificacion.getTotalPagado(),
                notificacion.getMensaje()
        );

        // Aquí podrías reemplazar este log por envío real de email, SMS, push, etc.
        log.info("🚀 Notificación procesada (simulada): {}", mensaje);
    }
}