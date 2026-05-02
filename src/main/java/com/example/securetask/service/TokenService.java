package com.example.securetask.service;

public interface TokenService {

    void saveRefreshToken(String email, String refreshToken, long expiry);

    String getRefreshToken(String email);

    void deleteRefreshToken(String email);
}