package com.example.room_booking.service;

import com.example.room_booking.entity.Booking;
import com.example.room_booking.repository.BookingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @Transactional
    public Booking saveBooking(Booking booking) {

        // ===== CHUẨN HOÁ DATA =====
        String user = booking.getUserName().trim();
        String room = booking.getRoom().trim().toLowerCase();

        booking.setUserName(user);
        booking.setRoom(room);

        // 🔥 QUAN TRỌNG: SET STATUS
        booking.setStatus("BOOKED");

        System.out.println("CHECK ROOM = [" + room + "]");

        // ===== CHECK TRÙNG =====
        if (bookingRepository.existsByRoomIgnoreCase(room)) {
            throw new RuntimeException("Phòng này đã được đặt!");
        }

        return bookingRepository.save(booking);
    }

    public List<Booking> findAll() {
        return bookingRepository.findAll();
    }
}
