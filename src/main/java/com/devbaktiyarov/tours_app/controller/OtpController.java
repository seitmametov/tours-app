package com.devbaktiyarov.tours_app.controller;

import com.devbaktiyarov.tours_app.dto.auth.JwtTokenPairDto;
import com.devbaktiyarov.tours_app.dto.auth.OtpConfirmRequestDto;
import com.devbaktiyarov.tours_app.dto.auth.TelegramRegistrationResponse;
import com.devbaktiyarov.tours_app.dto.auth.TelegramUserDto;
import com.devbaktiyarov.tours_app.service.security.OtpService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/api/otp")
@Tag(name = "API OTP", description = "Контроллер для регистрации и подтверждения через OTP")
public class OtpController {

    private final String botLink;

    private final OtpService otpService;

    public OtpController(@Value("${telegram.bot.url}")String botLink, OtpService otpService) {
        this.botLink = botLink;
        this.otpService = otpService;
    }

    @Operation(summary = "Регистрация пользователя и отправка OTP", description = "Регистрирует пользователя по номеру телефона и возвращает сгенерированный OTP", responses = {
            @ApiResponse(responseCode = "200", description = "OTP успешно сгенерирован")
    })
    @PostMapping("/register")
    public ResponseEntity<TelegramRegistrationResponse> register(@RequestBody TelegramUserDto userDto) {
        System.out.println("Received user DTO: " + userDto);
        return ResponseEntity.ok(otpService.registerUser(userDto));
    }

    @Operation(summary = "Подтверждение OTP и получение токенов", description = "Подтверждает OTP и возвращает access/refresh токены", responses = {
            @ApiResponse(responseCode = "200", description = "OTP подтверждён, токены выданы"),
            @ApiResponse(responseCode = "400", description = "OTP неверный или истёк")
    })
    @PostMapping("/confirm")
    public ResponseEntity<JwtTokenPairDto> confirmOtp(@RequestBody OtpConfirmRequestDto otpConfirmRequest) {
        JwtTokenPairDto tokenPair = otpService.confirmOtpAndGetToken(otpConfirmRequest);
        return ResponseEntity.ok(tokenPair);
    }

    @Operation(summary = "Получить ссылку на Telegram-бота")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Ссылка успешно получена")
    })
    @GetMapping("/link")
    public ResponseEntity<String> generateBotLink() {
        return ResponseEntity.ok(botLink);
    }
}
