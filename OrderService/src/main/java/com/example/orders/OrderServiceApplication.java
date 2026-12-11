package com.example.orders;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class OrderServiceApplication {

    public static void main(String[] args) {

        ConfigurableApplicationContext ap= SpringApplication.run(OrderServiceApplication.class, args);
        PrimaryOrderService primaryOrderService = ap.getBean(PrimaryOrderService.class);

    }


}
