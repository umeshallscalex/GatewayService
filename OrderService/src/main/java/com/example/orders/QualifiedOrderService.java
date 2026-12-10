package com.example.orders;

import org.springframework.stereotype.Service;

@Service("qualifiedOrderService")
public class QualifiedOrderService extends AbstractJpaOrderService {

    public QualifiedOrderService(OrderRepository orderRepository) {
        super(orderRepository);
    }
}
