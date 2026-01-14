package com.devbaktiyarov.tours_app.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserUpdateRequestDto {
    private String name;
    private String email;
    private String phoneNumber;
    private String password;
}
