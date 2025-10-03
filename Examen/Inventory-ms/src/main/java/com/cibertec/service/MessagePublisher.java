package com.cibertec.service;

import com.cibertec.dto.NotificacionStockDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;


@Service
@Slf4j
@RequiredArgsConstructor
public class MessagePublisher {

    private final RabbitTemplate rabbitTemplate;
    private final Jackson2JsonMessageConverter messageConverter;

    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    @Value("${rabbitmq.routing.key}")
    private String routingKey;
    public void publishStockActualizado(NotificacionStockDTO dto) {
        // Configurar el conversor JSON para mensajes
        rabbitTemplate.setMessageConverter(messageConverter);

        rabbitTemplate.convertAndSend(exchange, routingKey, dto);
        log.info("📤 Mensaje de stock actualizado publicado: {}", dto);
    }

    public void publishStockBajo(NotificacionStockDTO dto) {
        // Configurar el conversor JSON para mensajes
        rabbitTemplate.setMessageConverter(messageConverter);

        rabbitTemplate.convertAndSend(exchange, routingKey, dto);
        log.warn("⚠️ Mensaje de stock bajo publicado: {}", dto);
    }

}
