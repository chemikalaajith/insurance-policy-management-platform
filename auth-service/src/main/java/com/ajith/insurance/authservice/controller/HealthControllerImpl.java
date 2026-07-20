package com.ajith.insurance.authservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class HealthControllerImpl implements HealthContoller {

    @GetMapping("/health")
    public String health(){
        return "Auth Service is running";
    }
}
