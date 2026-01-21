package com.example.room_booking.repository;

import com.example.room_booking.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    boolean existsByRoomIgnoreCase(String room);
}
