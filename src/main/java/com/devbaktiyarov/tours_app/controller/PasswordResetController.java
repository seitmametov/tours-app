package com.devbaktiyarov.tours_app.controller;

import com.devbaktiyarov.tours_app.dto.auth.PasswordResetConfirmDto;
import com.devbaktiyarov.tours_app.service.security.PasswordResetService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/api/password-reset")
@RequiredArgsConstructor
@Tag(name = "API Сброс пароля", description = "Управление сбросом пароля пользователя")
public class PasswordResetController {

    private final PasswordResetService passwordResetService;

    @Operation(summary = "Запрос сброса пароля", description = "Отправляет ссылку для сброса пароля на указанный email")
    @PostMapping
    public ResponseEntity<?> requestReset(@RequestParam String email, HttpServletRequest servletRequest) {
        passwordResetService.initiateReset(email, servletRequest);
        return ResponseEntity.accepted().body("If account exists, reset link was sent.");
    }

    @Operation(summary = "Подтверждение сброса пароля", description = "Сбрасывает пароль пользователя по предоставленному токену и новому паролю")
    @PostMapping("/confirm")
    public ResponseEntity<?> confirmReset(@RequestBody PasswordResetConfirmDto request) {
        passwordResetService.resetPassword(request);
        return ResponseEntity.ok("Password reset successfully");
    }
}

