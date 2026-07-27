package com.ajith.insurance.authservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequest {

    @Email(message = "invalid email")
    @NotBlank(message = "email cannot be blank")
    private String email;
    @NotBlank(message = "password cammot be blank")
    private String password;
}
