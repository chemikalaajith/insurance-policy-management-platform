package com.ajith.insurance.authservice.controller;

import com.ajith.insurance.authservice.dto.ApiResponse;
import com.ajith.insurance.authservice.dto.LoginRequest;
import com.ajith.insurance.authservice.dto.LoginResponse;
import com.ajith.insurance.authservice.dto.RegisterRequest;
import org.springframework.security.core.Authentication;

public interface HealthContoller {

    String health();
    ApiResponse register(RegisterRequest registerRequest);
    LoginResponse login(LoginRequest loginRequest);
    String profile(Authentication  authentication);
}
