package com.shree.airlines.service.impl;


import com.razorpay.Order;
import com.shree.airlines.entity.Payment;

import com.shree.airlines.repository.PaymentRepository;
import com.shree.airlines.service.PaymentService;
import com.shree.airlines.service.RazorpayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.json.JSONObject;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final RazorpayService razorpayService;

    @Autowired
    public PaymentServiceImpl(PaymentRepository paymentRepository, RazorpayService razorpayService) {
        this.paymentRepository = paymentRepository;
        this.razorpayService = razorpayService;
    }

    @Override
    public Payment savePayment(Payment payment) {
        return paymentRepository.save(payment);
    }

    @Override
    public Optional<Payment> getPaymentById(Long paymentId) {
        return paymentRepository.findById(paymentId);
    }

    @Override
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    @Override
    public void deletePayment(Long paymentId) {
        paymentRepository.deleteById(paymentId);
    }

    // Create Razorpay order
    public Payment createRazorpayOrder(double amount, String currency, String receipt) throws Exception {
        // Create Razorpay order
        Order order = razorpayService.createOrder(amount, currency, receipt);
        String razorpayOrderId = order.get("id").toString();

        // Save payment details to the database
        Payment payment = new Payment(amount, "Razorpay", LocalDateTime.now(), "Pending", null, null, razorpayOrderId, null, null);
        return savePayment(payment);
    }

    // Verify Razorpay payment and update status
    public Payment verifyAndSavePayment(String razorpayPaymentId, String razorpayOrderId, String razorpaySignature) throws Exception {
        // Verify the payment signature
        boolean isVerified = razorpayService.verifyPaymentSignature(razorpayPaymentId, razorpayOrderId, razorpaySignature, "your-secret-key");

        if (isVerified) {
            // Update payment status in database
            Payment payment = paymentRepository.findByRazorpayOrderId(razorpayOrderId);
            payment.setRazorpayPaymentId(razorpayPaymentId);
            payment.setRazorpaySignature(razorpaySignature);
            payment.setPaymentStatus("Completed");
            return savePayment(payment);
        } else {
            throw new Exception("Payment verification failed");
        }
    }
}
