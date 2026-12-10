package com.example.orders;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

@SpringBootTest
class OrderServiceBeanSelectionTest {

    @Autowired
    private OrderService primaryOrderService;

    @Autowired
    @Qualifier("qualifiedOrderService")
    private OrderService qualifiedOrderService;

    @Test
    void selectsPrimaryBeanByTypeAndQualifiedBeanByName() {
        assertInstanceOf(PrimaryOrderService.class, primaryOrderService);
        assertInstanceOf(QualifiedOrderService.class, qualifiedOrderService);
    }
}
