package com.agroconnect.backend.service;

import com.agroconnect.backend.dto.AuthRequest;
import com.agroconnect.backend.dto.AuthResponse;
import com.agroconnect.backend.dto.RegisterRequest;
import com.agroconnect.backend.model.User;
import com.agroconnect.backend.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already in use");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole() != null ? request.getRole() : "farmer");
        user.setLocation(request.getLocation());

        userRepository.save(user);

        String dummyToken = "dummy-jwt-token-for-" + user.getEmail();

        return new AuthResponse(dummyToken, user, "User registered successfully");
    }

    public AuthResponse login(AuthRequest request) {
        Optional<User> optionalUser = userRepository.findByEmail(request.getEmail());

        if (optionalUser.isEmpty()) {
            throw new RuntimeException("User not found");
        }

        User user = optionalUser.get();

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        String dummyToken = "dummy-jwt-token-for-" + user.getEmail();

        return new AuthResponse(dummyToken, user, "Login successful");
    }
}
