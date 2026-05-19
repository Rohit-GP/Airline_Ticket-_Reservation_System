package com.example.trs.Service;

import com.example.trs.Entity.Seat;
import com.example.trs.Repository.SeatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SeatService {

    @Autowired
    private SeatRepository seatRepository;

    public List<Seat> getAvailableSeats(Long flightId) {
        return seatRepository.findAll()
                .stream()
                .filter(seat -> seat.getFlight().getFlightId() == flightId && seat.isAvailable())
                .toList();
    }

    public Seat lockSeat(Seat seat) {
        if (!seat.isAvailable()) {
            throw new RuntimeException("Seat already booked");
        }
        seat.setAvailable(false);
        return seatRepository.save(seat);
    }

    public void releaseSeat(Seat seat) {
        seat.setAvailable(true);
        seatRepository.save(seat);
    }
}