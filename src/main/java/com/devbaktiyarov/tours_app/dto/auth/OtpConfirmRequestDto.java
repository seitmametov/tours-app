package com.devbaktiyarov.tours_app.dto.auth;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OtpConfirmRequestDto {
    private String phoneNumber;
    private String otp;
}
