package com.shree.airlines.service;



import com.razorpay.Order;

public interface RazorpayService {
    Order createOrder(double amount, String currency, String receipt) throws Exception;
    boolean verifyPaymentSignature(String razorpayPaymentId, String razorpayOrderId, String razorpaySignature, String secretKey);
}

