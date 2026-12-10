package com.example.orders;

import java.util.List;
import java.util.Optional;

public interface OrderService {

    List<Order> findAll();

    Optional<Order> findById(Long id);

    Order create(Order order);

    Optional<Order> update(Long id, Order order);

    boolean delete(Long id);
}
