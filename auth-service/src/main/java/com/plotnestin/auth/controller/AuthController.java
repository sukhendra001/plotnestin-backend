package com.plotnestin.auth.controller;

import com.plotnestin.auth.dto.AuthResponse;
import com.plotnestin.auth.dto.LoginRequest;
import com.plotnestin.auth.dto.RegisterRequest;
import com.plotnestin.auth.dto.UserResponse;
import com.plotnestin.auth.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse register(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }

    // Logged-in user ki details. Token se email milti hai (authentication.getName()).
    @GetMapping("/me")
    public UserResponse me(Authentication authentication) {
        return authService.getUserByEmail(authentication.getName());
    }
}
