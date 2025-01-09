package com.yash.ohsb.service;

public interface PaymentService {
    String getRazorpayKeyId();
    String createOrder(int amount, String currency, String receipt);
    boolean verifySignature(String orderId, String paymentId, String signature);
}