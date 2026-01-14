package com.devbaktiyarov.tours_app.controller.security;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.devbaktiyarov.tours_app.dto.auth.RegistrationRequestDto;
import com.devbaktiyarov.tours_app.dto.auth.RegistrationResponseDto;
import com.devbaktiyarov.tours_app.service.security.UserRegistrationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("v1/api")
@Tag(name = "API регистрации", description = "Эндпоинты для регистрации")
public class RegistrationController {

    private final UserRegistrationService registrationService;

    public RegistrationController(UserRegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @Operation(summary = "Регистрация пользователя", security = @SecurityRequirement(name = ""))
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Пользователь успешно зарегистрирован",
                content = @Content(schema = @Schema(implementation = RegistrationResponseDto.class))),
        @ApiResponse(responseCode = "400", description = "Неверные данные запроса",
                content = @Content)
    })
    @PostMapping("/sign-up")
    public ResponseEntity<RegistrationResponseDto> registerUser(@RequestBody RegistrationRequestDto registrationDto, HttpServletRequest httpRequest) {
        return ResponseEntity.ok(registrationService.registerUser(registrationDto, httpRequest));        
    }


    @Operation(summary = "Подтверждение пользователя по коду верификации")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Пользователь успешно подтверждён"),
        @ApiResponse(responseCode = "400", description = "Неверный код или пользователь уже активирован")
    })
    @GetMapping("/verify")
    public ResponseEntity<String> verifyUser(@RequestParam(name = "code") String verificationCode) {

        boolean verified = registrationService.verifyUser(verificationCode);

        if (verified) {
            return ResponseEntity.ok("Пользователь успешно подтверждён");
        } else {
            return ResponseEntity.badRequest().body("Код подтверждения недействителен или пользователь уже активирован");
        }
    }    

    
    @Operation(
        summary = "Проверка существования никнейма",
        description = "Позволяет проверить, существует ли уже никнейм в базе данных true - никнейм занят, false - никнейм доступен"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Никнейм проверен"),
        @ApiResponse(responseCode = "400", description = "Неверный формат запроса")
    })
    @GetMapping("/exists/{nickname}")
    public ResponseEntity<Boolean> checkNicknameExists(
            @Parameter(description = "Проверяемый никнейм", example = "arsen123")
            @PathVariable String nickname) {
        boolean exists = registrationService.isNicknameTaken(nickname);
        return ResponseEntity.ok(exists);
    }

}
