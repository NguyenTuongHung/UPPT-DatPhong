package com.example.room_booking.messaging;

import com.example.room_booking.config.RabbitMQConfig;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class BookingConsumer {

    @RabbitListener(queues = RabbitMQConfig.QUEUE_NAME)
    public void receiveBooking(String message) {
        System.out.println("📩 Nhận booking từ RabbitMQ: " + message);
    }
}

