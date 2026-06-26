package com.securelife.audit.config;

import org.springframework.amqp.core.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;

@Configuration
public class RabbitMqConfig {
    @Value("${insurance.rabbitmq.exchange}")
    private String exchangeName;

    @Bean
    public DirectExchange insuranceExchange() { return new DirectExchange(exchangeName, true, false); }

    @Bean
    public Queue auditEventQueue() { return QueueBuilder.durable("audit.event.queue").build(); }

    @Bean
    public Binding auditBinding() { return BindingBuilder.bind(auditEventQueue()).to(insuranceExchange()).with("audit.event"); }
    @Bean
    public MessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }

}
