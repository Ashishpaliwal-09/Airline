package com.shree.airlines.service.impl;





import com.razorpay.RazorpayClient;
import com.shree.airlines.service.RazorpayService;
import com.razorpay.Order;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class RazorpayServiceImpl implements RazorpayService {

    private RazorpayClient razorpayClient;

    public RazorpayServiceImpl(@Value("${razorpay.key_id}") String keyId, 
                           @Value("${razorpay.key_secret}") String keySecret) throws Exception {
        this.razorpayClient = new RazorpayClient(keyId, keySecret);
    }

    // Create a Razorpay order
    public Order createOrder(double amount, String currency, String receipt) throws Exception {
        JSONObject orderRequest = new JSONObject();
        orderRequest.put("amount", (int) (amount * 100)); // Amount in paise
        orderRequest.put("currency", currency);
        orderRequest.put("receipt", receipt);

        return razorpayClient.orders.create(orderRequest);
    }

    // Method to verify Razorpay payment signature
    public boolean verifyPaymentSignature(String razorpayPaymentId, String razorpayOrderId, String razorpaySignature, String secretKey) {
        // Implement Razorpay signature verification logic here.
        return true; // Placeholder for actual verification logic
    }
}
