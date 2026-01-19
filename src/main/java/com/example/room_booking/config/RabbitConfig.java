package com.example.room_booking.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.core.Queue;

@Configuration
public class RabbitConfig {

    public static final String QUEUE_NAME = "bookingqueue";

    @Bean
    public Queue bookingqueue() {
        return new Queue(QUEUE_NAME, false);
    }
}

