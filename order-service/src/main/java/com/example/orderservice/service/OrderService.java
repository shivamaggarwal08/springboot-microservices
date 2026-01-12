package com.example.orderservice.service;

import com.example.orderservice.model.Order;
import com.example.orderservice.repository.OrderRepository;
import com.example.orderservice.vo.UserVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Value("${user.service.url}")
    private String userServiceUrl;

    public Order createOrder(Order order) {
        // Validate user exists using User Service
        String userUrl = userServiceUrl + "/" + order.getUserId();
        try {
            UserVO user = restTemplate.getForObject(userUrl, UserVO.class);
            if (user == null) {
                throw new RuntimeException("User not found via User Service");
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to verify user: " + e.getMessage());
        }

        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }
}
