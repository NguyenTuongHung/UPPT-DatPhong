package com.example.room_booking.controller;

import com.example.room_booking.entity.Booking;
import com.example.room_booking.service.BookingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    // ================= POST BOOK =================
    @PostMapping("/book")
    public Booking bookRoom(@RequestBody Booking booking) {

        System.out.println("POST /book");
        System.out.println("user = " + booking.getUserName());
        System.out.println("room = " + booking.getRoom());

        return bookingService.saveBooking(booking);
    }

    // ================= GET LIST =================
    @GetMapping("/bookings")
    public List<Booking> getBookings() {
        return bookingService.findAll();
    }

    // ================= HANDLE ERROR =================
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntime(RuntimeException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ex.getMessage());
    }
}
