package com.devbaktiyarov.tours_app.controller.security;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devbaktiyarov.tours_app.dto.auth.AuthenticationRequestDto;
import com.devbaktiyarov.tours_app.dto.auth.AuthenticationResponseDto;
import com.devbaktiyarov.tours_app.dto.auth.JwtTokenPairDto;
import com.devbaktiyarov.tours_app.dto.auth.RefreshJwtTokenDto;
import com.devbaktiyarov.tours_app.service.security.AuthenticationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("v1/api")
@Tag(name = "API аутентификации", description = "Эндпоинты для аутентификации")
public class AuthenticationContoller {
    
    private final AuthenticationService authService;

    public AuthenticationContoller(AuthenticationService authService) {
        this.authService = authService;
    }
    @Operation(summary = "Логин и JWT токен", security = @SecurityRequirement(name = ""))
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Вход успешно выполнен",
                     content = @Content(schema = @Schema(implementation = AuthenticationResponseDto.class))),
        @ApiResponse(responseCode = "401", description = "Не правальный логин или пароль",
                     content = @Content)
    })
    @PostMapping("/sign-in")
    public ResponseEntity<AuthenticationResponseDto> login(@RequestBody AuthenticationRequestDto authRequest) {
        return ResponseEntity.ok(authService.login(authRequest));
    }


    @Operation(summary = "Получение новых access и refresh токенов по старому")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Новые токены получен",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = JwtTokenPairDto.class))),
        @ApiResponse(responseCode = "400", description = "Неверный или просроченный refresh токен",
            content = @Content)
    })
    @PostMapping("/refresh")
    public ResponseEntity<JwtTokenPairDto> getNewRefreshToken(@RequestBody RefreshJwtTokenDto jwtRequestDto) {
        return ResponseEntity.ok(authService.refreshTokens(jwtRequestDto));
    }
    
}
