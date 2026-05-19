package com.example.trs.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.trs.Entity.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    
}
