package com.ajith.insurance.authservice.config;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
public class PropertyConfig {

    @Value("jwt.secret")
    private String jwtSecret;
    @Value("jwt.expiration")
    private String jwtExpiryDuration;
}
