package com.example.securetask.controller;

import com.example.securetask.dto.request.LoginRequest;
import com.example.securetask.dto.request.RefreshRequest;
import com.example.securetask.dto.request.RegisterRequest;
import com.example.securetask.dto.response.AuthResponse;
import com.example.securetask.dto.response.SimpleResponse;
import com.example.securetask.security.JwtService;
import com.example.securetask.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    private final JwtService jwtService;

    @PostMapping("/register")
    public ResponseEntity<SimpleResponse> register(@Valid @RequestBody RegisterRequest request){
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request){
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refreshToken(
            @RequestBody RefreshRequest request
    ) {
        return ResponseEntity.ok(
                authService.refreshToken(request.getRefreshToken())
        );
    }
    @PostMapping("/logout")
    public ResponseEntity<String> logout(HttpServletRequest request) {

        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new RuntimeException("No token found");
        }

        String token = authHeader.substring(7);
        String email = jwtService.extractUsername(token);

        authService.logout(email);

        return ResponseEntity.ok("Logged out successfully");
    }
}
