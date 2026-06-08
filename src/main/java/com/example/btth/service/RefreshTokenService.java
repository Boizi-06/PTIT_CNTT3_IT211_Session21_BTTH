package com.example.btth.service;

import com.example.btth.entity.RefreshToken;
import com.example.btth.entity.User;
import com.example.btth.repository.RefreshTokenRepository;
import com.example.btth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final UserRepository userRepository;

    @Value("${jwt.refresh-expiration}")
    private Long refreshTokenDurationMs;

    public RefreshToken createRefreshToken(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        RefreshToken refreshToken = RefreshToken.builder()
                .user(user)
                .token(UUID.randomUUID().toString())
                .expiryDate(
                        Instant.now()
                                .plusMillis(refreshTokenDurationMs)
                )
                .revoked(false)
                .build();

        return refreshTokenRepository.save(refreshToken);
    }

    public RefreshToken verifyExpiration(
            RefreshToken token
    ) {

        if (token.getExpiryDate().isBefore(
                Instant.now()
        )) {

            refreshTokenRepository.delete(token);

            throw new RuntimeException(
                    "Refresh Token expired"
            );
        }

        if (token.isRevoked()) {
            throw new RuntimeException(
                    "Refresh Token revoked"
            );
        }

        return token;
    }

    public void revokeAllUserTokens(User user) {
        refreshTokenRepository.deleteByUser(user);
    }
}