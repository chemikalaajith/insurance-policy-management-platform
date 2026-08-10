package com.ajith.insurance.authservice.controller;

import com.ajith.insurance.authservice.dto.ApiResponse;
import com.ajith.insurance.authservice.dto.LoginRequest;
import com.ajith.insurance.authservice.dto.LoginResponse;
import com.ajith.insurance.authservice.dto.RegisterRequest;
import com.ajith.insurance.authservice.service.AuthService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@Slf4j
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
    public ApiResponse register(@Valid @RequestBody RegisterRequest registerRequest) {

        authService.register(registerRequest);
        return new ApiResponse("user Registered successfully");
    }

    @Override
    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest loginRequest) {
        return authService.login(loginRequest);
    }

    @Override
    @PostMapping("/profile")
    public String profile(Authentication authentication) {
        log.info("entered profile api");
        return "Welcome " + authentication.getName();
    }
}
