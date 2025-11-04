package com.learnhub.controller;

import com.learnhub.entity.Course;
import com.learnhub.entity.Order;
import com.learnhub.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor

public class OrderController {

    private final OrderService orderService;

    @PostMapping("/checkout")
    public ResponseEntity<Order> checkout(Authentication authentication) {
        try {
            String email = authentication.getName();
            Order order = orderService.checkout(email);
            return ResponseEntity.ok(order);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<Order>> getUserOrders(Authentication authentication) {
        try {
            String email = authentication.getName();
            List<Order> orders = orderService.getUserOrders(email);
            return ResponseEntity.ok(orders);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/my-courses")
    public ResponseEntity<List<Course>> getPurchasedCourses(Authentication authentication) {
        try {
            String email = authentication.getName();
            List<Course> courses = orderService.getPurchasedCourses(email);
            return ResponseEntity.ok(courses);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}