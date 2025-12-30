package com.shree.airlines.repository;

import com.shree.airlines.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

	Payment findByRazorpayOrderId(String razorpayOrderId);
   
}
