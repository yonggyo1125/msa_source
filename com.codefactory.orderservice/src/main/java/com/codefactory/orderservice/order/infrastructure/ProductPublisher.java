package com.codefactory.orderservice.order.infrastructure;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

@Component
@RefreshScope
@RequiredArgsConstructor
public class ProductPublisher {
    private final RabbitTemplate rabbitTemplate;

    @Value("${rabbit.product.exchange}")
    private String exchange;

    @Value("${rabbit.product.routing-key}")
    private String routingKey;

    public void publish(ProductMessage payload) {
        rabbitTemplate.convertAndSend(exchange, routingKey, payload
        );
    }
}
