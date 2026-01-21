package com.example.room_booking.messaging;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class BookingConsumer {

    @RabbitListener(queues = "bookingqueue")
    public void receive(String message) {
        System.out.println("📩 Rabbit received: " + message);
    }
}
