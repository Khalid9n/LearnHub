package com.learnhub.controller;

import com.learnhub.dto.CartRequest;
import com.learnhub.entity.Course;
import com.learnhub.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor

public class CartController {

    private final CartService cartService;

    @GetMapping
    public ResponseEntity<List<Course>> getCart(Authentication authentication) {
        try {
            String email = authentication.getName();
            List<Course> cart = cartService.getCart(email);
            return ResponseEntity.ok(cart);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/add")
    public ResponseEntity<String> addToCart(@RequestBody CartRequest request,
                                            Authentication authentication) {
        try {
            String email = authentication.getName();
            cartService.addToCart(email, request.getCourseId());
            return ResponseEntity.ok("Course added to cart");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/remove/{courseId}")
    public ResponseEntity<String> removeFromCart(@PathVariable Long courseId,
                                                 Authentication authentication) {
        try {
            String email = authentication.getName();
            cartService.removeFromCart(email, courseId);
            return ResponseEntity.ok("Course removed from cart");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/clear")
    public ResponseEntity<String> clearCart(Authentication authentication) {
        try {
            String email = authentication.getName();
            cartService.clearCart(email);
            return ResponseEntity.ok("Cart cleared");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}