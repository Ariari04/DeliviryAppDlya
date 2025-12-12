package com.deliveryapp.backend.controller;

import com.deliveryapp.backend.dto.AssignCourierRequest;
import com.deliveryapp.backend.dto.CreateOrderRequest;
import com.deliveryapp.backend.dto.OrderResponseDto;
import com.deliveryapp.backend.dto.UpdateOrderStatusRequest;
import com.deliveryapp.backend.service.OrderService;
import com.deliveryapp.backend.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {
    private final OrderService orderService;
    private final UserService userService;

    public OrderController(OrderService orderService, UserService userService) {
        this.orderService = orderService;
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<OrderResponseDto> createOrder(
            @Valid @RequestBody CreateOrderRequest request,
            Authentication authentication) {
        String phoneNumber = authentication.getName();
        Integer userId = userService.getUserIdByPhoneNumber(phoneNumber);
        OrderResponseDto order = orderService.createOrder(request, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }

    @GetMapping
    public ResponseEntity<List<OrderResponseDto>> getAllOrders() {
        List<OrderResponseDto> orders = orderService.getAllOrders();
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponseDto> getOrderById(@PathVariable Integer id) {
        OrderResponseDto order = orderService.getOrderById(id);
        return ResponseEntity.ok(order);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<OrderResponseDto>> getOrdersByUserId(@PathVariable Integer userId) {
        List<OrderResponseDto> orders = orderService.getOrdersByUserId(userId);
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/my-orders")
    public ResponseEntity<List<OrderResponseDto>> getMyOrders(Authentication authentication) {
        String phoneNumber = authentication.getName();
        Integer userId = userService.getUserIdByPhoneNumber(phoneNumber);
        List<OrderResponseDto> orders = orderService.getOrdersByUserId(userId);
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/courier/{courierId}")
    public ResponseEntity<List<OrderResponseDto>> getOrdersByCourierId(@PathVariable Integer courierId) {
        List<OrderResponseDto> orders = orderService.getOrdersByCourierId(courierId);
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/my-deliveries")
    public ResponseEntity<List<OrderResponseDto>> getMyDeliveries(Authentication authentication) {
        String phoneNumber = authentication.getName();
        Integer courierId = userService.getCourierIdByPhoneNumber(phoneNumber);
        if (courierId == null) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        List<OrderResponseDto> orders = orderService.getOrdersByCourierId(courierId);
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/available")
    public ResponseEntity<List<OrderResponseDto>> getAvailableOrders() {
        List<OrderResponseDto> orders = orderService.getAvailableOrders();
        return ResponseEntity.ok(orders);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<OrderResponseDto> updateOrderStatus(
            @PathVariable Integer id,
            @Valid @RequestBody UpdateOrderStatusRequest request) {
        OrderResponseDto order = orderService.updateOrderStatus(id, request);
        return ResponseEntity.ok(order);
    }

    @PutMapping("/{id}/assign")
    public ResponseEntity<OrderResponseDto> assignCourierToOrder(
            @PathVariable Integer id,
            @Valid @RequestBody AssignCourierRequest request) {
        OrderResponseDto order = orderService.assignCourierToOrder(id, request.getCourierId());
        return ResponseEntity.ok(order);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Integer id) {
        orderService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }
}

