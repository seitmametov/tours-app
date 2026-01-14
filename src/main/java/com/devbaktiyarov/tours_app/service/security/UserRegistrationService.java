package com.devbaktiyarov.tours_app.service.security;

import com.devbaktiyarov.tours_app.dto.auth.RegistrationRequestDto;
import com.devbaktiyarov.tours_app.dto.auth.RegistrationResponseDto;
import jakarta.servlet.http.HttpServletRequest;

public interface UserRegistrationService {
    RegistrationResponseDto registerUser(RegistrationRequestDto requestDto, HttpServletRequest httpRequest);
    boolean verifyUser(String verificationCode);
    boolean isNicknameTaken(String nickname);
}
