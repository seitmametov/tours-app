package com.devbaktiyarov.tours_app.dto;

import lombok.Data;

import java.util.Set;

@Data
public class UserProfileResponseDto {
    private Long id;
    private String name;
    private String image;
    private String nickname;
    private String email;
    private String phoneNumber;
    private Set<String> roles;
}
