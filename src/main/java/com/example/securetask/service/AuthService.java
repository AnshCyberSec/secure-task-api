package com.example.securetask.service;

import com.example.securetask.dto.request.LoginRequest;
import com.example.securetask.dto.request.RegisterRequest;
import com.example.securetask.dto.response.AuthResponse;
import com.example.securetask.dto.response.SimpleResponse;

public interface AuthService {

    SimpleResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    AuthResponse refreshToken(String refreshToken);

    void logout(String email);
}