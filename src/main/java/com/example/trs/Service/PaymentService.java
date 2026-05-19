package com.example.trs.Service;

import com.example.trs.Entity.Payment;
import com.example.trs.Repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    public Payment makePayment(Payment payment) {

        payment.setPaymentTime(LocalDateTime.now());

        return paymentRepository.save(payment);
    }
}