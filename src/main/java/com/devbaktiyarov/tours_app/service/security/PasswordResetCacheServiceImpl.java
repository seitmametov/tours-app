package com.devbaktiyarov.tours_app.service.security;

import com.devbaktiyarov.tours_app.entity.User;
import com.devbaktiyarov.tours_app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PasswordResetCacheServiceImpl implements PasswordResetCacheService {

    private final UserRepository userRepository;
    private final PasswordEncoder  passwordEncoder;

    @Override
    @CachePut(value = "resetPasswordCache", key = "#token")
    public String saveToken(String token, String email) {
        return email;
    }

    @Override
    @Cacheable(value = "resetPasswordCache", key = "#token")
    public String getEmailByToken(String token) {
        return null;
    }

    @Override
    @CacheEvict(value = "resetPasswordCache", key = "#token")
    public void evictToken(String token) {
    }

    @Override
    public void resetPassword(String token, String newPassword) {
        String email = getEmailByToken(token);
        if (email == null) {
            throw new IllegalArgumentException("Invalid token");
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found for email: " + email));
        user.setPassword(passwordEncoder.encode(newPassword)); 
        userRepository.save(user);
        evictToken(token);
    }

}
