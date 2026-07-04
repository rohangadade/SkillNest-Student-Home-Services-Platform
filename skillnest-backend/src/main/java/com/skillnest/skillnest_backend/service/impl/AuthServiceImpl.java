package com.skillnest.skillnest_backend.service.impl;

import com.skillnest.skillnest_backend.dto.request.LoginRequest;
import com.skillnest.skillnest_backend.dto.request.RegisterRequest;
import com.skillnest.skillnest_backend.dto.response.ApiResponse;
import com.skillnest.skillnest_backend.dto.response.LoginResponse;
import com.skillnest.skillnest_backend.entity.User;
import com.skillnest.skillnest_backend.repository.UserRepository;
import com.skillnest.skillnest_backend.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.skillnest.skillnest_backend.security.jwt.JwtUtil;
import com.skillnest.skillnest_backend.security.userdetails.CustomUserDetails;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @Override
    public ApiResponse register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            return new ApiResponse(false, "Email already exists");
        }

        if (userRepository.existsByMobile(request.getMobile())) {
            return new ApiResponse(false, "Mobile number already exists");
        }

        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .mobile(request.getMobile())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole())
                .build();

        userRepository.save(user);

        return new ApiResponse(true, "User Registered Successfully");
    }

    @Override
    public LoginResponse login(LoginRequest request) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        CustomUserDetails userDetails =
                (CustomUserDetails) authentication.getPrincipal();

        String token = jwtUtil.generateToken(userDetails);

        return new LoginResponse(
                token,
                userDetails.getUser().getFullName(),
                userDetails.getUser().getEmail(),
                userDetails.getUser().getRole().name()
        );
    }
}