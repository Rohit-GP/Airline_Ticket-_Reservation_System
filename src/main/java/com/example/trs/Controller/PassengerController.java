package com.example.trs.Controller;

import com.example.trs.Entity.Passenger;
import com.example.trs.Repository.PassengerRepository;
import com.example.trs.Service.PassengerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/passengers")
public class PassengerController {

    @Autowired
    private PassengerService passengerService;

    @Autowired
    private PassengerRepository passengerRepository;

    @PostMapping("/register")
    public Passenger register(@RequestBody Passenger passenger) {
        return passengerService.registerPassenger(passenger);
    }

    @PostMapping("/login")
    public Passenger login(@RequestParam String email,
                           @RequestParam String password) {

        return passengerRepository
                .findByEmailAndPassword(email, password)
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));
    }

    @GetMapping
    public List<Passenger> getAll() {
        return passengerService.getAllPassengers();
    }
}