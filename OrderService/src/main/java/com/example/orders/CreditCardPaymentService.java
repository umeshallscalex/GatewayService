package com.example.orders;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
public class CreditCardPaymentService implements PaymentService {
    @Override
    public void processPayment(Order order, String paymentType) {
        // Implement credit card payment processing logic here
        System.out.println("Processing credit card payment for order: " + order.getId());
    }
}
