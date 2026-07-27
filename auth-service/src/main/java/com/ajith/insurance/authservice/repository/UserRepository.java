package com.ajith.insurance.authservice.repository;

import com.ajith.insurance.authservice.entity.User;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {

    boolean existsByEmail(@Valid @NotBlank String email);

    Optional<User> findByEmail(@Valid @NotBlank String email);
}
