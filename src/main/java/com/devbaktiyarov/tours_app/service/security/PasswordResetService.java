package com.devbaktiyarov.tours_app.service.security;


import com.devbaktiyarov.tours_app.dto.auth.PasswordResetConfirmDto;
import jakarta.servlet.http.HttpServletRequest;

public interface PasswordResetService {
    void initiateReset(String email, HttpServletRequest request);
    void resetPassword(PasswordResetConfirmDto passwordResetConfirmDto);
}
