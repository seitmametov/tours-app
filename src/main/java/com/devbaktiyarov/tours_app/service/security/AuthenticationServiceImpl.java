package com.devbaktiyarov.tours_app.service.security;


import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.devbaktiyarov.tours_app.dto.auth.AuthenticationRequestDto;
import com.devbaktiyarov.tours_app.dto.auth.AuthenticationResponseDto;
import com.devbaktiyarov.tours_app.dto.auth.JwtTokenPairDto;
import com.devbaktiyarov.tours_app.dto.auth.RefreshJwtTokenDto;
import com.devbaktiyarov.tours_app.entity.User;
import com.devbaktiyarov.tours_app.repository.UserRepository;
import java.util.Optional;


@Service
public class AuthenticationServiceImpl implements AuthenticationService  {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;

    public AuthenticationServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder,
            JwtProvider jwtProvider) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtProvider = jwtProvider;
    }

    @Override
    public AuthenticationResponseDto login(AuthenticationRequestDto authRequest) {
        String identifier = authRequest.getIdentifier();
        String password = authRequest.getPassword();

        Optional<User> userOpt;
        if (identifier.contains("@")) {
            userOpt = userRepository.findByEmail(identifier);
        } else {
            userOpt = userRepository.findByNickname(identifier);
        }

        return userOpt
                .filter(user -> passwordEncoder.matches(password, user.getPassword()))
                .filter(User::isEnabled)
                .map(user -> {
                    String accessToken = jwtProvider.generateAccessToken(user);
                    String refreshToken = jwtProvider.generateRefreshToken(user);
                    var jwtToken = new AuthenticationResponseDto();
                    jwtToken.setAccessToken(accessToken);
                    jwtToken.setRefreshToken(refreshToken);
                    return jwtToken;
                })
                .orElseThrow(() -> new RuntimeException("Wrong username or password"));
    }

    
    @Override
    public JwtTokenPairDto refreshTokens(RefreshJwtTokenDto refreshRequest) {
        String nickname = jwtProvider.validateRefreshToken(refreshRequest.getRefreshToken());

        return userRepository.findByNickname(nickname)
                .map(user -> {
                    String accessToken = jwtProvider.generateAccessToken(user);
                    String refreshToken = jwtProvider.generateRefreshToken(user);
                    return new JwtTokenPairDto(accessToken, refreshToken);
                })
                .orElseGet(() -> new JwtTokenPairDto(null, null));
    }

}
