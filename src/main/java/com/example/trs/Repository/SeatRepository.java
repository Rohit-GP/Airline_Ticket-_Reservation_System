package com.example.trs.Repository;

import org.springframework.stereotype.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.trs.Entity.Seat;

@Repository
public interface SeatRepository extends JpaRepository<Seat, Long> {
    
    List<Seat> findByIsAvailableTrue();

    List<Seat> findByClassType(String classType);
}
