package com.deliveryapp.backend.controller;

import com.deliveryapp.backend.dto.TopUpBalanceRequest;
import com.deliveryapp.backend.model.User;
import com.deliveryapp.backend.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/profile")
    public ResponseEntity<User> getProfile(Authentication authentication) {
        String phoneNumber = authentication.getName();
        User user = userService.getUserByPhoneNumber(phoneNumber);
        // Пароль автоматически исключается из JSON благодаря @JsonIgnore
        return ResponseEntity.ok(user);
    }

    @PutMapping("/profile")
    public ResponseEntity<User> updateProfile(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String phoneNumber,
            Authentication authentication) {
        String currentPhoneNumber = authentication.getName();
        Integer userId = userService.getUserIdByPhoneNumber(currentPhoneNumber);
        User updatedUser = userService.updateUserProfile(userId, name, phoneNumber);
        // Пароль автоматически исключается из JSON благодаря @JsonIgnore
        return ResponseEntity.ok(updatedUser);
    }

    @GetMapping("/balance")
    public ResponseEntity<BigDecimal> getBalance(Authentication authentication) {
        String phoneNumber = authentication.getName();
        Integer userId = userService.getUserIdByPhoneNumber(phoneNumber);
        BigDecimal balance = userService.getBalance(userId);
        return ResponseEntity.ok(balance);
    }

    @PostMapping("/balance/topup")
    public ResponseEntity<User> topUpBalance(
            @Valid @RequestBody TopUpBalanceRequest request,
            Authentication authentication) {
        String phoneNumber = authentication.getName();
        Integer userId = userService.getUserIdByPhoneNumber(phoneNumber);
        User user = userService.topUpBalance(userId, request);
        // Пароль автоматически исключается из JSON благодаря @JsonIgnore
        return ResponseEntity.ok(user);
    }
}

