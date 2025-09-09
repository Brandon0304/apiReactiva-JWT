package com.example.authapi.service;

import com.example.authapi.config.JwtUtil;
import com.example.authapi.model.*;
import com.example.authapi.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public Mono<String> register(RegisterRequest request) {
        return userRepository.findByUsername(request.username())
                .flatMap(existing -> Mono.<String>error(new RuntimeException("Username exists")))
                .switchIfEmpty(Mono.defer(() -> {
                    User user = new User(null, request.username(),
                            passwordEncoder.encode(request.password()),
                            request.email(), request.role(), null, null);
                    return userRepository.save(user)
                            .map(saved -> jwtUtil.generateToken(saved.username(), saved.role()));
                }));
    }

    public Mono<String> login(LoginRequest request) {
        return userRepository.findByUsername(request.username())
                .filter(user -> passwordEncoder.matches(request.password(), user.password()))
                .switchIfEmpty(Mono.error(new RuntimeException("Invalid credentials")))
                .map(user -> jwtUtil.generateToken(user.username(), user.role()));
    }
}
