package com.devbaktiyarov.tours_app.service;

import com.devbaktiyarov.tours_app.dto.ChangeNicknameDto;
import com.devbaktiyarov.tours_app.dto.ChangePasswordRequestDto;
import com.devbaktiyarov.tours_app.dto.UserProfileResponseDto;
import com.devbaktiyarov.tours_app.dto.UserUpdateRequestDto;
import com.devbaktiyarov.tours_app.entity.User;
import com.devbaktiyarov.tours_app.exception.FileStorageException;
import com.devbaktiyarov.tours_app.mapper.UserProfileMapper;
import com.devbaktiyarov.tours_app.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class UserProfileServiceImpl implements UserProfileService {

    private final UserRepository userRepository;
    private final UserProfileMapper userProfileMapper;
    private final PasswordEncoder passwordEncoder;
    private final ImageStorageService imageStorageService;

    @Override
    public UserProfileResponseDto toUserProfileResponse(User user) {
        return userProfileMapper.toDto(user);
    }

    @Override
    public UserProfileResponseDto updateUserProfile(String nickname, UserUpdateRequestDto request) {
        User user = userRepository.findByNickname(nickname)
                .orElseThrow(() -> new IllegalArgumentException("Unauthorized"));

        if (request.getName() != null) {
            user.setName(request.getName());
        }
        if (request.getEmail() != null) {
            user.setEmail(request.getEmail());
        }
        if (request.getPhoneNumber() != null) {
            user.setPhoneNumber(request.getPhoneNumber());
        }

        User updatedUser = userRepository.save(user);
        return userProfileMapper.toDto(updatedUser);
    }

    @Override
    public void changePassword(String nickname, ChangePasswordRequestDto request) {
        User user = userRepository.findByNickname(nickname)
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));

        if (!passwordEncoder.matches(request.getOldPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid credentials");
        }

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
    }

    @Override
    public void uploadProfilePhoto(String nickname, MultipartFile photo) {
        User user = userRepository.findByNickname(nickname)
                .orElseThrow(() -> new IllegalArgumentException("Unauthorized"));

        String uploadedFilename = imageStorageService.uploadFile(photo);

        user.setImageName(uploadedFilename);
        userRepository.save(user);
    }

    @Override
    public boolean deleteProfilePhoto(String nickname) {
        User user = userRepository.findByNickname(nickname)
                .orElseThrow(() -> new IllegalArgumentException("Unauthorized"));

        if (user.getImageName() != null) {
            boolean deleted = imageStorageService.deleteFile(user.getImageName());
            if (deleted) {
                user.setImageName(null);
                userRepository.save(user);
                return true;
            } else {
                throw new FileStorageException("Could not delete profile photo");
            }
        }
        return false;
    }

    @Override
    public void changeNickname(ChangeNicknameDto changeNicknameDto, String currentNickname) { 
        User user = userRepository.findByNickname(currentNickname)
                .orElseThrow(() -> new IllegalArgumentException("Unauthorized"));

        if (userRepository.existsByNickname(changeNicknameDto.getNewNickname())) {
            throw new IllegalArgumentException("Nickname taken");
        }

        user.setNickname(changeNicknameDto.getNewNickname());
        userRepository.save(user);
    }
}
