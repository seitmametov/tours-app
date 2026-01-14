package com.devbaktiyarov.tours_app.service.security;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.devbaktiyarov.tours_app.dto.auth.RegistrationRequestDto;
import com.devbaktiyarov.tours_app.dto.auth.RegistrationResponseDto;
import com.devbaktiyarov.tours_app.entity.Role;
import com.devbaktiyarov.tours_app.entity.User;
import com.devbaktiyarov.tours_app.exception.UserAlreadyExistsException;
import com.devbaktiyarov.tours_app.mapper.RegistrationRequestMapper;
import com.devbaktiyarov.tours_app.repository.RoleRepository;
import com.devbaktiyarov.tours_app.repository.UserRepository;
import com.devbaktiyarov.tours_app.service.EmailService;
import com.devbaktiyarov.tours_app.util.UrlUtil;

import jakarta.servlet.http.HttpServletRequest;

import java.security.SecureRandom;
import java.util.HashSet;
import java.util.Set;

@Service
public class UserRegistrationServiceImpl implements UserRegistrationService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    public UserRegistrationServiceImpl(UserRepository userRepository, RoleRepository roleRepository,
            PasswordEncoder passwordEncoder, @Qualifier("smtpEmailService")EmailService emailService) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
    }


    @Override
    public RegistrationResponseDto registerUser(RegistrationRequestDto requestDto, HttpServletRequest httpRequest) {
        userRepository.findByEmail(requestDto.getEmail())
                .ifPresent(user -> { 
                    throw new UserAlreadyExistsException("User with this email already exists");
                });

        userRepository.findByNickname(requestDto.getNickaname())
            .ifPresent(user -> {
                throw new UserAlreadyExistsException("User with this nickname already exists");
            });        

        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("Role not found"));
        User user = RegistrationRequestMapper.toEntity(requestDto);
        user.setPassword(passwordEncoder.encode(requestDto.getPassword()));
        user.setNickname(requestDto.getNickaname());
        Set<Role> roles = new HashSet<>();
        roles.add(userRole);
        user.setRoles(roles);
        user.setEnabled(false);
        SecureRandom secureRandom = new SecureRandom();
        user.setVerificationCode(String.valueOf(secureRandom.nextInt(10000)));

        emailService.sendVerificationEmail(user, UrlUtil.getSiteURL(httpRequest));

        userRepository.save(user);

        

        return RegistrationRequestMapper.toResponseDto(user);
    }


    @Override
    public boolean verifyUser(String verificationCode) {
        return userRepository.findByVerificationCode(verificationCode)
            .filter(user -> !user.isEnabled())
            .map(user -> {
                user.setVerificationCode(null);
                user.setEnabled(true);
                userRepository.save(user);
                return true;
            })
            .orElse(false);
    }



    @Override
    public boolean isNicknameTaken(String nickname) {
        return userRepository.existsByNickname(nickname);
    }



    
}
