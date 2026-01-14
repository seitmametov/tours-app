package com.devbaktiyarov.tours_app.mapper;

import com.devbaktiyarov.tours_app.dto.auth.RegistrationRequestDto;
import com.devbaktiyarov.tours_app.dto.auth.RegistrationResponseDto;
import com.devbaktiyarov.tours_app.entity.User;

public class RegistrationRequestMapper {
    
    public static User toEntity(final RegistrationRequestDto registrationRequestDto) {
        var user = new User();

        user.setEmail(registrationRequestDto.getEmail());
        return user;
    }

    public static RegistrationResponseDto toResponseDto(User user) {
        var registrationResponse = new RegistrationResponseDto();
        registrationResponse.setEmail(user.getEmail());
        return registrationResponse;
    }    

}
