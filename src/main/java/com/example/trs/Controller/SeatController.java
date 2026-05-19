package com.example.trs.Controller;

import com.example.trs.Entity.Seat;
import com.example.trs.Repository.SeatRepository;
import com.example.trs.Service.SeatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/seats")
public class SeatController {

    @Autowired
    private SeatService seatService;

    @Autowired
    private SeatRepository seatRepository;

    @GetMapping("/available/{flightId}")
    public List<Seat> getAvailableSeats(@PathVariable Long flightId) {
        return seatService.getAvailableSeats(flightId);
    }

    @PostMapping("/add")
    public Seat addSeat(@RequestBody Seat seat) {
        return seatRepository.save(seat);
    }
}