package com.deliveryapp.backend.controller;

import com.deliveryapp.backend.dto.UpdateCourierLocationRequest;
import com.deliveryapp.backend.dto.UpdateCourierStatusRequest;
import com.deliveryapp.backend.model.Courier;
import com.deliveryapp.backend.service.CourierService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/couriers")
@CrossOrigin(origins = "*")
public class CourierController {
    private final CourierService courierService;

    public CourierController(CourierService courierService) {
        this.courierService = courierService;
    }

    @GetMapping("/profile")
    public ResponseEntity<Courier> getProfile(Authentication authentication) {
        String phoneNumber = authentication.getName();
        Courier courier = courierService.getCourierByPhoneNumber(phoneNumber);
        // Пароль автоматически исключается из JSON благодаря @JsonIgnore
        return ResponseEntity.ok(courier);
    }

    @PutMapping("/status")
    public ResponseEntity<Courier> updateStatus(
            @Valid @RequestBody UpdateCourierStatusRequest request,
            Authentication authentication) {
        String phoneNumber = authentication.getName();
        Integer courierId = courierService.getCourierIdByPhoneNumber(phoneNumber);
        Courier courier = courierService.updateCourierStatus(courierId, request);
        // Пароль автоматически исключается из JSON благодаря @JsonIgnore
        return ResponseEntity.ok(courier);
    }

    @PutMapping("/location")
    public ResponseEntity<Courier> updateLocation(
            @Valid @RequestBody UpdateCourierLocationRequest request,
            Authentication authentication) {
        String phoneNumber = authentication.getName();
        Integer courierId = courierService.getCourierIdByPhoneNumber(phoneNumber);
        Courier courier = courierService.updateCourierLocation(courierId, request);
        // Пароль автоматически исключается из JSON благодаря @JsonIgnore
        return ResponseEntity.ok(courier);
    }

    @GetMapping("/balance")
    public ResponseEntity<BigDecimal> getBalance(Authentication authentication) {
        String phoneNumber = authentication.getName();
        Integer courierId = courierService.getCourierIdByPhoneNumber(phoneNumber);
        BigDecimal balance = courierService.getCourierBalance(courierId);
        return ResponseEntity.ok(balance);
    }

    @GetMapping("/available")
    public ResponseEntity<List<Courier>> getAvailableCouriers() {
        List<Courier> couriers = courierService.getAvailableCouriers();
        // Пароли автоматически исключаются из JSON благодаря @JsonIgnore
        return ResponseEntity.ok(couriers);
    }
}

