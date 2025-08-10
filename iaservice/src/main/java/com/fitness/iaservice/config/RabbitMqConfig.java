package com.fitness.iaservice.config;

import lombok.Getter;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
@Getter
public class RabbitMqConfig {

    public static final String QUEUE_NAME_ACTIVITY = "${rabbitmq.queue.name}";
    public static final String EXCHANGE_NAME_ACTIVITY = "${rabbitmq.exchange.name}";
    public static final String ROUTING_KEY_ACTIVITY = "${rabbitmq.routing.key}";

    @Value(QUEUE_NAME_ACTIVITY)
    private String queueName;

    @Value(EXCHANGE_NAME_ACTIVITY)
    private String exchangeName;

    @Value(ROUTING_KEY_ACTIVITY)
    private String routingKey;


    @Bean
    public Queue activityQueue(){
        return new Queue(queueName, true);
    }

    @Bean
    public DirectExchange activityExchange(){
        return new DirectExchange(exchangeName);
    }

    @Bean
    public Binding activityBinding(Queue activtyQueue, DirectExchange activityExchange){
        return BindingBuilder
                .bind(activtyQueue)
                .to(activityExchange)
                .with(routingKey);
    }

    @Bean
    public MessageConverter jsonMessageConverter(){
        return new Jackson2JsonMessageConverter();
    }
}
