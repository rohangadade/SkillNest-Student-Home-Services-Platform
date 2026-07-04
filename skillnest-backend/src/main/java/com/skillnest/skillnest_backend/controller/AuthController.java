package com.skillnest.skillnest_backend.controller;

import com.skillnest.skillnest_backend.dto.request.LoginRequest;
import com.skillnest.skillnest_backend.dto.request.RegisterRequest;
import com.skillnest.skillnest_backend.dto.response.ApiResponse;
import com.skillnest.skillnest_backend.dto.response.LoginResponse;
import com.skillnest.skillnest_backend.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ApiResponse register(@Valid @RequestBody RegisterRequest request) {

        return authService.register(request);

    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {

        return authService.login(request);

    }

}