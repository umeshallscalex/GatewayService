package com.example.demo;

import java.math.BigDecimal;

public record OrderResponse(Long id, String productName, int quantity, BigDecimal unitPrice, Integer employeeId) {
}
