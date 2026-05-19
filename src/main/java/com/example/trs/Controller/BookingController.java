package com.example.trs.Controller;

import com.example.trs.Entity.*;
import com.example.trs.Service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/book")
    public Booking bookTicket(
             @RequestParam Long passengerId,
        @RequestParam Long flightId,
        @RequestParam Long seatId,
        @RequestParam double price
    ) {
        return bookingService.createBooking(passengerId, flightId, seatId, price);
    }

    @PutMapping("/cancel/{bookingId}")
    public String cancelBooking(@PathVariable Long bookingId) {
        bookingService.cancelBooking(bookingId);
        return "Booking Cancelled Successfully";
    }
}