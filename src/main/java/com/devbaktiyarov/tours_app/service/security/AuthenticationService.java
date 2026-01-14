package com.devbaktiyarov.tours_app.service.security;

import com.devbaktiyarov.tours_app.dto.auth.AuthenticationRequestDto;
import com.devbaktiyarov.tours_app.dto.auth.AuthenticationResponseDto;
import com.devbaktiyarov.tours_app.dto.auth.JwtTokenPairDto;
import com.devbaktiyarov.tours_app.dto.auth.RefreshJwtTokenDto;

public interface AuthenticationService {

    AuthenticationResponseDto login(AuthenticationRequestDto authRequest);

    JwtTokenPairDto refreshTokens(RefreshJwtTokenDto refreshRequest);
}