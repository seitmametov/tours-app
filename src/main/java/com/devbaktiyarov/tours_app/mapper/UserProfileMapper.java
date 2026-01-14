package com.devbaktiyarov.tours_app.mapper;

import com.devbaktiyarov.tours_app.dto.UserProfileResponseDto;
import com.devbaktiyarov.tours_app.entity.User;
import com.devbaktiyarov.tours_app.util.ImageUrlUtil;

import lombok.RequiredArgsConstructor;

import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserProfileMapper {
    
    private final ImageUrlUtil imageUrlUtil;


    public UserProfileResponseDto toDto(User user) {
        UserProfileResponseDto dto = new UserProfileResponseDto();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setImage(imageUrlUtil.buildImageUrl(user.getImageName()));
        dto.setNickname(user.getNickname());
        dto.setEmail(user.getEmail());
        dto.setPhoneNumber(user.getPhoneNumber());

        dto.setRoles(user.getRoles().stream()
                .map(role -> role.getName())
                .collect(Collectors.toSet()));


        return dto;
    }
}
