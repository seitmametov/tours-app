package com.devbaktiyarov.tours_app.service.security;

public interface PasswordResetCacheService {
    String saveToken(String token, String email);

    String getEmailByToken(String token);

    void evictToken(String token);

    void resetPassword(String token, String email);
}
