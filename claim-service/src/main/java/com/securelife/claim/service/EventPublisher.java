package com.securelife.claim.service;

import com.securelife.claim.dto.ClaimEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class EventPublisher {

    private final RabbitTemplate rabbitTemplate;

    @Value("${insurance.rabbitmq.exchange}")
    private String exchangeName;

    public EventPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publish(String routingKey, ClaimEvent event) {
        rabbitTemplate.convertAndSend(exchangeName, routingKey, event);
    }
}
