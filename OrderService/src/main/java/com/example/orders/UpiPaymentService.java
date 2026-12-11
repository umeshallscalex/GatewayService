package com.example.orders;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
public class UpiPaymentService implements PaymentService {
    @Override
    public void processPayment(Order order, String paymentType) {
        // Implement UPI payment processing logic here
        System.out.println("Processing UPI payment for order: " + order.getId());
    }
}
