package com.cibertec.events;

import com.cibertec.dto.NotificacionPagoDTO;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class NotificationSender {

    private final RabbitTemplate rabbitTemplate;

    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    @Value("${rabbitmq.routing.key}")
    private String routingKey;

    public void sendNotificacionPago(NotificacionPagoDTO dto) {
        rabbitTemplate.convertAndSend(exchange, routingKey, dto);
        log.info("📤 Notificación de PAGO enviada como JSON: {}", dto);
    }

    public void sendMensajeTexto(String mensaje) {
        rabbitTemplate.convertAndSend(exchange, routingKey, mensaje);
        log.info("📤 Mensaje de texto enviado: {}", mensaje);
    }
}
