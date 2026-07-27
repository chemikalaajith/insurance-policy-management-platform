package com.ajith.insurance.authservice.controller;

import com.ajith.insurance.authservice.dto.LoginRequest;
import com.ajith.insurance.authservice.dto.RegisterRequest;
import com.ajith.insurance.authservice.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class HealthControllerImpl implements HealthContoller {

    private final AuthService authService;

    public HealthControllerImpl(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/health")
    public String health(){
        return "Auth Service is running";
    }

    @Override
    @PostMapping("/register")
    public String register(@Valid @RequestBody RegisterRequest registerRequest) {

        authService.register(registerRequest);
        return "user Registered successfully";
    }

    @Override
    @PostMapping("/login")
    public String login(@Valid @RequestBody LoginRequest loginRequest) {
        return authService.login(loginRequest);
    }
}
