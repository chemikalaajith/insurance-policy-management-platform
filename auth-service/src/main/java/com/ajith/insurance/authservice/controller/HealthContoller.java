package com.ajith.insurance.authservice.controller;

import com.ajith.insurance.authservice.dto.LoginRequest;
import com.ajith.insurance.authservice.dto.RegisterRequest;

public interface HealthContoller {

    String health();
    String register(RegisterRequest registerRequest);
    String login(LoginRequest loginRequest);
}
