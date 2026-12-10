package com.example.orders;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class PrimaryOrderService extends AbstractJpaOrderService {

    public PrimaryOrderService(OrderRepository orderRepository) {
        super(orderRepository);
    }
}
