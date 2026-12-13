package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EmployeeOrderService {
    private final EmployeeRepository employeeRepository;
    private final RestClient orderServiceClient;

    public EmployeeOrderService(
            EmployeeRepository employeeRepository,
            @Value("${orders.service.base-url:http://localhost:8087}") String orderServiceBaseUrl) {
        this.employeeRepository = employeeRepository;
        this.orderServiceClient = RestClient.builder().baseUrl(orderServiceBaseUrl).build();
    }

    public ResponseEntity<OrderResponse> placeOrder(int employeeId, PlaceOrderRequest request) {
        if (!employeeRepository.existsById(employeeId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee " + employeeId + " not found");
        }

        try {
            OrderResponse order = orderServiceClient.post()
                    .uri("/orders/create")
                    .body(new OrderPlacementRequest(
                            request.productName(),
                            request.quantity(),
                            request.unitPrice(),
                            employeeId))
                    .retrieve()
                    .body(OrderResponse.class);
            return ResponseEntity.status(HttpStatus.CREATED).body(order);
        } catch (RestClientResponseException exception) {
            throw new ResponseStatusException(
                    exception.getStatusCode(), "OrderService rejected the order", exception);
        } catch (ResourceAccessException exception) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_GATEWAY, "OrderService is unavailable", exception);
        }
    }

    private record OrderPlacementRequest(String productName, int quantity, java.math.BigDecimal unitPrice, int employeeId) {
    }
}
