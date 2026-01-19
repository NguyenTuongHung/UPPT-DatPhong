package com.example.room_booking.controller;

import com.example.room_booking.entity.Booking;
import com.example.room_booking.service.BookingService;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/book")
    public Booking bookRoom(@RequestBody Booking booking) {
        return bookingService.saveBooking(booking);
    }
}





