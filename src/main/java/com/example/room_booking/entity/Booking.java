package com.example.room_booking.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userName;
    private String room;

    public Long getId() {
        return id;
    }

    public String getUserName() {
        return userName;
    }

    public String getRoom() {
        return room;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setRoom(String room) {
        this.room = room;
    }
}



