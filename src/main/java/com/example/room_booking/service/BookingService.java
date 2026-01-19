package com.example.room_booking.service;

import com.example.room_booking.entity.Booking;
import com.example.room_booking.messaging.BookingProducer;
import com.example.room_booking.repository.BookingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final BookingProducer bookingProducer;

    public BookingService(BookingRepository bookingRepository,
                          BookingProducer bookingProducer) {
        this.bookingRepository = bookingRepository;
        this.bookingProducer = bookingProducer;
    }

    @Transactional
    public Booking saveBooking(Booking booking) {
        Booking saved = bookingRepository.save(booking);
        bookingProducer.send(saved.toString());
        return saved;
    }
}





