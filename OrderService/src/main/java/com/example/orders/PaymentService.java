package com.example.orders;

public interface PaymentService {
    void processPayment(Order order, String paymentType);
}
