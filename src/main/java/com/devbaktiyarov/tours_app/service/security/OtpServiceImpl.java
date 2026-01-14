package com.devbaktiyarov.tours_app.service.security;

import java.util.Random;
import java.util.Set;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.devbaktiyarov.tours_app.dto.auth.JwtTokenPairDto;
import com.devbaktiyarov.tours_app.dto.auth.OtpConfirmRequestDto;
import com.devbaktiyarov.tours_app.dto.auth.TelegramRegistrationResponse;
import com.devbaktiyarov.tours_app.dto.auth.TelegramUserDto;
import com.devbaktiyarov.tours_app.entity.Role;
import com.devbaktiyarov.tours_app.entity.User;
import com.devbaktiyarov.tours_app.repository.RoleRepository;
import com.devbaktiyarov.tours_app.repository.UserRepository;
import com.devbaktiyarov.tours_app.util.RandomUtil;

@Service
public class OtpServiceImpl implements OtpService {

    private final Random random = new Random();

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final OtpCacheService otpCacheService;
    private final JwtProvider jwtProvider;
    private final PasswordEncoder passwordEncoder;

    public OtpServiceImpl(UserRepository userRepository, RoleRepository roleRepository,
            OtpCacheService otpCacheService, JwtProvider jwtProvider,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.otpCacheService = otpCacheService;
        this.jwtProvider = jwtProvider;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public TelegramRegistrationResponse registerUser(TelegramUserDto userDto) {
        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("Role not found"));

        final String[] rawPasswordHolder = new String[1];
        final boolean[] isNewUser = { false };

        String phoneNumber = userDto.getPhoneNumber();
        if (phoneNumber != null && !phoneNumber.startsWith("+")) {
            phoneNumber = "+" + phoneNumber;
        }

        final String finalPhoneNumber = phoneNumber;

        User user = userRepository.findByPhoneNumber(finalPhoneNumber)
                .orElseGet(() -> {
                    isNewUser[0] = true;

                    User newUser = new User();
                    newUser.setPhoneNumber(finalPhoneNumber);
                    newUser.setEnabled(false);
                    newUser.setRoles(Set.of(userRole));

                    String username = RandomUtil.generateRandomUsername();
                    newUser.setNickname(username);

                    String rawPassword = RandomUtil.generateRandomPassword();
                    rawPasswordHolder[0] = rawPassword;

                    newUser.setPassword(passwordEncoder.encode(rawPassword));

                    return userRepository.save(newUser);
                });

        String otp = generateOtp();
        otpCacheService.saveOtp(user.getPhoneNumber(), otp);

        return new TelegramRegistrationResponse(
                otp,
                user.getNickname(),
                isNewUser[0] ? rawPasswordHolder[0] : null);
    }

    @Override
    public String generateOtp() {
        int otp = random.nextInt(9000) + 1000;
        return String.valueOf(otp);
    }

    @Override
    public JwtTokenPairDto confirmOtpAndGetToken(OtpConfirmRequestDto otpConfirmRequest) {
        if (!otpCacheService.validateOtp(otpConfirmRequest.getPhoneNumber(), otpConfirmRequest.getOtp())) {
            throw new RuntimeException("Invalid OTP");
        }
        User user = userRepository.findByPhoneNumber(otpConfirmRequest.getPhoneNumber())
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setEnabled(true);
        userRepository.save(user);

        String accessToken = jwtProvider.generateAccessToken(user);
        String refreshToken = jwtProvider.generateRefreshToken(user);

        return new JwtTokenPairDto(accessToken, refreshToken);
    }

}
