package com.shree.airlines.controller;

import com.shree.airlines.entity.Payment;
import com.shree.airlines.service.impl.PaymentServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentServiceImpl paymentService;

    @Autowired
    public PaymentController(PaymentServiceImpl paymentService) {
        this.paymentService = paymentService;
    }

    // API to create Razorpay order
    @PostMapping("/create-order")
    public Payment createOrder(@RequestParam double amount, 
                               @RequestParam String currency, 
                               @RequestParam String receipt) throws Exception {
        return paymentService.createRazorpayOrder(amount, currency, receipt);
    }

    // API to verify Razorpay payment
    @PostMapping("/verify-payment")
    public Payment verifyPayment(@RequestParam String razorpayPaymentId,
                                 @RequestParam String razorpayOrderId,
                                 @RequestParam String razorpaySignature) throws Exception {
        return paymentService.verifyAndSavePayment(razorpayPaymentId, razorpayOrderId, razorpaySignature);
    }

    // API to fetch all payments
    @GetMapping("/")
    public List<Payment> getAllPayments() {
        return paymentService.getAllPayments();
    }

    // API to get payment by ID
    @GetMapping("/{paymentId}")
    public Payment getPaymentById(@PathVariable Long paymentId) {
        return paymentService.getPaymentById(paymentId).orElse(null);
    }

    // API to delete a payment by ID
    @DeleteMapping("/{paymentId}")
    public void deletePayment(@PathVariable Long paymentId) {
        paymentService.deletePayment(paymentId);
    }
}
