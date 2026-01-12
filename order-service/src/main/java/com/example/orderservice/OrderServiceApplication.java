package com.example.orderservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class OrderServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderServiceApplication.class, args);
    }

    // Note: Using RestTemplate for simplicity as per requirements.
    // In a production app, I would probably use Feign Client or WebClient.
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
