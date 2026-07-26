package com.ajith.insurance.authservice.service;

import com.ajith.insurance.authservice.dto.RegisterRequest;
import com.ajith.insurance.authservice.entity.User;
import com.ajith.insurance.authservice.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void register(RegisterRequest registerRequest){

        User user = new User();
        user.setEmail(registerRequest.getEmail());
        user.setName(registerRequest.getName());
        user.setPassword(registerRequest.getPassword());

        userRepository.save(user);

    }
}
