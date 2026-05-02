package com.example.securetask.service.impl;

import com.example.securetask.service.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class TokenServiceImpl implements TokenService {

    private final StringRedisTemplate redisTemplate;

    //  Save token with expiry
    @Override
    public void saveRefreshToken(String email, String refreshToken, long expiry) {
        redisTemplate.opsForValue().set(email, refreshToken, expiry, TimeUnit.MILLISECONDS);
    }

    //  Get token
    @Override
    public String getRefreshToken(String email) {
        return redisTemplate.opsForValue().get(email);
    }

    //  Delete token (logout)
    @Override
    public void deleteRefreshToken(String email) {
        redisTemplate.delete(email);
    }
}