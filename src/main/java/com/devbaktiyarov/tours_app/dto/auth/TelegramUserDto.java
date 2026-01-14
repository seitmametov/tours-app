package com.devbaktiyarov.tours_app.dto.auth;

import lombok.Data;

@Data
public class TelegramUserDto {
    private Long chatId;
    private String phoneNumber;
}
