package com.example.trs.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long seatId;
    
    private String seatNo;
    private String classType; 
    @Column(name = "is_available")
    private boolean isAvailable;

    @ManyToOne
    @JoinColumn(name = "flightId")
    private Flight flight;

    @OneToOne(mappedBy = "seat")
    private Booking booking;
}