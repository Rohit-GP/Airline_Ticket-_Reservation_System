package com.example.trs.Service;

import com.example.trs.Entity.*;
import com.example.trs.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private SeatRepository seatRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private PassengerRepository passengerRepository;   

    @Autowired
    private FlightRepository flightRepository;        


    public Booking createBooking(Long passengerId, Long flightId, Long seatId, double price) {

        Passenger passenger = passengerRepository.findById(passengerId)
                .orElseThrow(() -> new RuntimeException("Passenger not found"));

        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() -> new RuntimeException("Flight not found"));

        Seat seat = seatRepository.findById(seatId)
                .orElseThrow(() -> new RuntimeException("Seat not found"));

        if (!seat.isAvailable()) {
            throw new RuntimeException("Seat already booked");
        }

        seat.setAvailable(false);
        seatRepository.save(seat);

        Booking booking = new Booking();
        booking.setPassenger(passenger);
        booking.setFlight(flight);
        booking.setSeat(seat);
        booking.setPrice(price);
        booking.setStatus("BOOKED");
        booking.setBookingTime(LocalDateTime.now());

        return bookingRepository.save(booking);
    }


    public void cancelBooking(Long bookingId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        Seat seat = booking.getSeat();
        seat.setAvailable(true);
        seatRepository.save(seat);

        booking.setStatus("CANCELLED");
        bookingRepository.save(booking);
    }
}