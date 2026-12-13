package com.example.demo;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record PlaceOrderRequest(
        @NotBlank String productName,
        @Min(1) int quantity,
        @DecimalMin(value = "0.0", inclusive = false) BigDecimal unitPrice) {
}
