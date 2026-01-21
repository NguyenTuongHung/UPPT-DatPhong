package com.example.room_booking.entity;

import jakarta.persistence.*;

@Entity
@Table(
    name = "bookings",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = "room")
    }
)
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_name", nullable = false)
    private String userName;

    @Column(name = "room", nullable = false)
    private String room;

    // 🔥 FIX LỖI Ở ĐÂY
    @Column(name = "status", nullable = false)
    private String status;

    // ===== GET =====
    public Long getId() {
        return id;
    }

    public String getUserName() {
        return userName;
    }

    public String getRoom() {
        return room;
    }

    public String getStatus() {
        return status;
    }

    // ===== SET =====
    public void setId(Long id) {
        this.id = id;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setRoom(String room) {
        this.room = room;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
