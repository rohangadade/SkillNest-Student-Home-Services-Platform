package com.skillnest.skillnest_backend.service;

import com.skillnest.skillnest_backend.dto.request.LoginRequest;
import com.skillnest.skillnest_backend.dto.request.RegisterRequest;
import com.skillnest.skillnest_backend.dto.response.ApiResponse;
import com.skillnest.skillnest_backend.dto.response.LoginResponse;

public interface AuthService {

    ApiResponse register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

}