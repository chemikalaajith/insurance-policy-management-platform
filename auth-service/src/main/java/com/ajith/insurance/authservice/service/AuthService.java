package com.ajith.insurance.authservice.service;

import com.ajith.insurance.authservice.dto.LoginRequest;
import com.ajith.insurance.authservice.dto.LoginResponse;
import com.ajith.insurance.authservice.dto.RegisterRequest;
import com.ajith.insurance.authservice.entity.User;
import com.ajith.insurance.authservice.exception.EmailAlreadyExistsException;
import com.ajith.insurance.authservice.exception.InvalidCredentialsException;
import com.ajith.insurance.authservice.repository.UserRepository;
import jakarta.validation.Valid;
import org.aspectj.apache.bcel.classfile.annotation.RuntimeTypeAnnos;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JWTService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JWTService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public void register(RegisterRequest registerRequest){

        User user = new User();
        user.setEmail(registerRequest.getEmail());
        user.setName(registerRequest.getName());
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new EmailAlreadyExistsException("Email already exists");
        }

        userRepository.save(user);

    }

    public LoginResponse login(LoginRequest loginRequest) {
        Optional<User> optionalUser = userRepository.findByEmail(loginRequest.getEmail());
        if (optionalUser.isEmpty())
            throw new RuntimeException("User not found");
        User user = optionalUser.get();

        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())){
            throw new InvalidCredentialsException("Wrong password");
        }

        String token = jwtService.generateToken(loginRequest.getEmail());
        return new LoginResponse(
                token,
                "Bearer",
                3600L);
    }
}
