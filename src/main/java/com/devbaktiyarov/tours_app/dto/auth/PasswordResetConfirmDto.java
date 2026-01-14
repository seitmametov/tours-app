package com.devbaktiyarov.tours_app.dto.auth;

import lombok.Data;

@Data
public class PasswordResetConfirmDto {
    private String token;
    private String newPassword;
}
