package com.devbaktiyarov.tours_app.controller;

import com.devbaktiyarov.tours_app.dto.ChangeNicknameDto;
import com.devbaktiyarov.tours_app.dto.ChangePasswordRequestDto;
import com.devbaktiyarov.tours_app.dto.UserProfileResponseDto;
import com.devbaktiyarov.tours_app.dto.UserUpdateRequestDto;
import com.devbaktiyarov.tours_app.service.UserProfileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.http.MediaType;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.devbaktiyarov.tours_app.entity.User;

@RequiredArgsConstructor
@RestController
@RequestMapping("/v1/api/profiles")
@Tag(name = "API Профиль пользователя", description = "Получение и обновление данных текущего пользователя")
public class UserProfileController {

    private final UserProfileService userProfileService;

    @Operation(summary = "Получить данные профиля", description = "Возвращает текущие данные аутентифицированного пользователя")
    @GetMapping("/me")
    public ResponseEntity<UserProfileResponseDto> getCurrentUserProfile(
            @AuthenticationPrincipal User currentUser) {

        UserProfileResponseDto response = userProfileService.toUserProfileResponse(currentUser);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Обновить профиль текущего пользователя", description = "Обновляет данные профиля аутентифицированного пользователя")
    @PutMapping("/me")
    public ResponseEntity<UserProfileResponseDto> updateUserProfile(
            @AuthenticationPrincipal User currentUser,
            @RequestBody UserUpdateRequestDto updateRequest) {

        UserProfileResponseDto updatedProfile = userProfileService.updateUserProfile(currentUser.getNickname(),
                updateRequest);
        return ResponseEntity.ok(updatedProfile);
    }

    @Operation(summary = "Изменить пароль", description = "Позволяет пользователю изменить пароль, указав текущий и новый")
    @PutMapping("/me/password")
    public ResponseEntity<?> changePassword(
            @AuthenticationPrincipal User currentUser,
            @RequestBody ChangePasswordRequestDto request) {

        userProfileService.changePassword(currentUser.getNickname(), request);
        return ResponseEntity.ok("Password changed successfully");
    }

    @Operation(summary = "Загрузить фото профиля", description = "Позволяет пользователю загрузить или обновить своё фото профиля")
    @PutMapping(value = "/me/photo", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadProfilePhoto(
            @AuthenticationPrincipal User currentUser,
            @RequestPart("photo") MultipartFile photo) {

        userProfileService.uploadProfilePhoto(currentUser.getNickname(), photo);
        return ResponseEntity.ok("Profile photo uploaded successfully");
    }


    @Operation(summary = "Удалить фото профиля", description = "Позволяет пользователю удалить своё фото профиля")
    @DeleteMapping("/me/photo") 
    public ResponseEntity<?> deleteProfilePhoto(
            @AuthenticationPrincipal User currentUser) {

        boolean deleted = userProfileService.deleteProfilePhoto(currentUser.getNickname());
        if (deleted) {
            return ResponseEntity.ok("Profile photo deleted successfully");
        } else {
            return ResponseEntity.status(404).body("Profile photo not found");
        }
    }

    @Operation(summary = "Изменить никнейм", description = "Позволяет пользователю изменить свой никнейм")
    @PutMapping("/me/nickname")
    public ResponseEntity<?> changeNickname(
            @AuthenticationPrincipal User currentUser,
            @RequestBody ChangeNicknameDto changeNicknameDto) {
        userProfileService.changeNickname(changeNicknameDto, currentUser.getNickname());
        return ResponseEntity.ok("Nickname changed successfully");
    }

}
