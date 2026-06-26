package com.securelife.notification.config;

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
    public Queue claimRegisteredQueue() { return QueueBuilder.durable("claim.registered.queue").build(); }

    @Bean
    public Queue claimApprovedQueue() { return QueueBuilder.durable("claim.approved.queue").build(); }

    @Bean
    public Queue claimRejectedQueue() { return QueueBuilder.durable("claim.rejected.queue").build(); }

    @Bean
    public Queue documentUploadedQueue() { return QueueBuilder.durable("claim.document.uploaded.queue").build(); }

    @Bean
    public Binding claimRegisteredBinding() { return BindingBuilder.bind(claimRegisteredQueue()).to(insuranceExchange()).with("claim.registered"); }

    @Bean
    public Binding claimApprovedBinding() { return BindingBuilder.bind(claimApprovedQueue()).to(insuranceExchange()).with("claim.approved"); }

    @Bean
    public Binding claimRejectedBinding() { return BindingBuilder.bind(claimRejectedQueue()).to(insuranceExchange()).with("claim.rejected"); }

    @Bean
    public Binding documentUploadedBinding() { return BindingBuilder.bind(documentUploadedQueue()).to(insuranceExchange()).with("document.uploaded"); }
    @Bean
    public MessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }

}
