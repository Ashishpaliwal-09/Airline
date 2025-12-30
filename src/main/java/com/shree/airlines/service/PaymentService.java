package com.shree.airlines.service;

import com.shree.airlines.entity.Payment;

import java.util.List;
import java.util.Optional;

public interface PaymentService {
    Payment savePayment(Payment payment);
    Optional<Payment> getPaymentById(Long paymentId);
    List<Payment> getAllPayments();
    void deletePayment(Long paymentId);
}
