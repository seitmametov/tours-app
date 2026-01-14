package com.devbaktiyarov.tours_app.service.security;

import com.devbaktiyarov.tours_app.dto.auth.JwtTokenPairDto;
import com.devbaktiyarov.tours_app.dto.auth.OtpConfirmRequestDto;
import com.devbaktiyarov.tours_app.dto.auth.TelegramRegistrationResponse;
import com.devbaktiyarov.tours_app.dto.auth.TelegramUserDto;

public interface OtpService {
    TelegramRegistrationResponse registerUser(TelegramUserDto  userDto);

    String generateOtp();

    JwtTokenPairDto confirmOtpAndGetToken(OtpConfirmRequestDto otpConfirmRequest);
}
