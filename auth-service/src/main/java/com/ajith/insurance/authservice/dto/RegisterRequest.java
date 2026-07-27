package com.ajith.insurance.authservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotNull(message = "name is required")
    private String name;
    @Email(message = "invalid email format")
    @NotNull(message = "email is required")
    private String email;
    @Size(min = 8, message = "password must be at least  length of 8")
    @NotNull(message = "Password is required")
    private String password;
}
