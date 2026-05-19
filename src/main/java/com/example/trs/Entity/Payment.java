package com.example.trs.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Payment {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long paymentId;
    
    private String paymentMethod;
    private double amount;
    private LocalDateTime paymentTime;

    @OneToOne
    @JoinColumn(name = "bookingId")
    private Booking booking;
}
