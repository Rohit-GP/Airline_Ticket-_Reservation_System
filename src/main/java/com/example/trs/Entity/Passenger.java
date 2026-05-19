package com.example.trs.Entity;

import java.util.List;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Passenger {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long passengerId;
    
    private String name;
    private String email;
    private String phoneNumber;
    private String passportNumber;  
    private String password;  
    
    @OneToMany(mappedBy = "passenger", cascade = CascadeType.ALL)
    private List<Booking> bookings;
}
