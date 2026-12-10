package com.example.orders;

import java.util.List;
import java.util.Optional;

abstract class AbstractJpaOrderService implements OrderService {

    private final OrderRepository orderRepository;

    protected AbstractJpaOrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    @Override
    public Optional<Order> findById(Long id) {
        return orderRepository.findById(id);
    }

    @Override
    public Order create(Order order) {
        return orderRepository.save(order);
    }

    @Override
    public Optional<Order> update(Long id, Order order) {
        return orderRepository.findById(id)
                .map(existingOrder -> {
                    existingOrder.setProductName(order.getProductName());
                    existingOrder.setQuantity(order.getQuantity());
                    existingOrder.setUnitPrice(order.getUnitPrice());
                    return orderRepository.save(existingOrder);
                });
    }

    @Override
    public boolean delete(Long id) {
        if (!orderRepository.existsById(id)) {
            return false;
        }
        orderRepository.deleteById(id);
        return true;
    }
}
