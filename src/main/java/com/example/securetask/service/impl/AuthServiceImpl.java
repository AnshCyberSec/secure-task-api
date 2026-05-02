package com.example.securetask.service.impl;

import com.example.securetask.dto.request.LoginRequest;
import com.example.securetask.dto.request.RegisterRequest;
import com.example.securetask.dto.response.AuthResponse;
import com.example.securetask.dto.response.SimpleResponse;
import com.example.securetask.entity.Role;
import com.example.securetask.entity.User;
import com.example.securetask.repository.UserRepository;
import com.example.securetask.security.JwtService;
import com.example.securetask.service.AuthService;
import com.example.securetask.service.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    @Value("${jwt.refresh-token-expiration}")
    private long refreshTokenExpiry;

    private final TokenService tokenService;

    @Override
    public SimpleResponse register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.ROLE_USER)
                .build();

        userRepository.save(user);

        return SimpleResponse.builder()
                .message("User registered successfully")
                .build();
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(()-> new RuntimeException("User not found"));

        String accessToken = jwtService.generateToken(user.getEmail());
        String refreshToken = jwtService.generateRefreshToken(user.getEmail());

        tokenService.saveRefreshToken(user.getEmail(), refreshToken, refreshTokenExpiry);

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }
    @Override
    public AuthResponse refreshToken(String refreshToken) {

        //  Extract email
        String email = jwtService.extractUsername(refreshToken);

        // take token from Redis
        String storedToken = tokenService.getRefreshToken(email);

        //  Validate
        if (storedToken == null || !storedToken.equals(refreshToken)) {
            throw new RuntimeException("Invalid refresh token");
        }

        // Check expiry
        if (!jwtService.isTokenValid(refreshToken, email)) {
            throw new RuntimeException("Refresh token expired");
        }

        //  Generate new access token
        String newAccessToken = jwtService.generateToken(email);

        return AuthResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(refreshToken) // same reuse
                .build();
    }

    @Override
    public void logout(String email) {
        tokenService.deleteRefreshToken(email);
    }
}
