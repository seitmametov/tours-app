package com.devbaktiyarov.tours_app.service.security;

import com.devbaktiyarov.tours_app.dto.auth.PasswordResetConfirmDto;
import com.devbaktiyarov.tours_app.entity.User;
import com.devbaktiyarov.tours_app.repository.UserRepository;
import com.devbaktiyarov.tours_app.service.EmailService;
import com.devbaktiyarov.tours_app.util.UrlUtil;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PasswordResetServiceImpl implements PasswordResetService {

    private final UserRepository userRepository;
    private final PasswordResetCacheService passwordResetCacheService;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    @Override
    public void initiateReset(String email, HttpServletRequest request) {
        Optional<User> userOpt = userRepository.findByEmail(email);

        if (userOpt.isPresent()) {
            String token = UUID.randomUUID().toString();
            passwordResetCacheService.saveToken(token, email);
            emailService.sendResetPasswordEmail(email, token,  UrlUtil.getSiteURL(request));
        }
    }

    @Override
    public void resetPassword(PasswordResetConfirmDto passwordResetConfirmDto) {
        String token = passwordResetConfirmDto.getToken();
        String newPassword = passwordResetConfirmDto.getNewPassword();
        if (token == null || newPassword == null) {
            throw new IllegalArgumentException("Token and new password must not be null");
        }

        String email = passwordResetCacheService.getEmailByToken(token);
        if (email == null) {
            throw new IllegalArgumentException("Invalid token");
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found for email: " + email));

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
        passwordResetCacheService.evictToken(token);
    }

  
}

