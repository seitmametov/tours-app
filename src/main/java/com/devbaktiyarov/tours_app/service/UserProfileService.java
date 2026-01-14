package com.devbaktiyarov.tours_app.service;

import com.devbaktiyarov.tours_app.dto.ChangeNicknameDto;
import com.devbaktiyarov.tours_app.dto.ChangePasswordRequestDto;
import com.devbaktiyarov.tours_app.dto.UserProfileResponseDto;
import com.devbaktiyarov.tours_app.dto.UserUpdateRequestDto;
import com.devbaktiyarov.tours_app.entity.User;


import org.springframework.web.multipart.MultipartFile;

public interface UserProfileService {
    UserProfileResponseDto toUserProfileResponse(User user);
    UserProfileResponseDto updateUserProfile(String nickname, UserUpdateRequestDto request);
    void changePassword(String nickname, ChangePasswordRequestDto request);
    void uploadProfilePhoto(String nickname, MultipartFile photo);
    boolean deleteProfilePhoto(String nickname);
    void changeNickname(ChangeNicknameDto changeNicknameDto, String currentNickname);
}
