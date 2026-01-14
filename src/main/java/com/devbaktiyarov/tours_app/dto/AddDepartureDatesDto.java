package com.devbaktiyarov.tours_app.dto;

import lombok.Data;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;

@Data
public class AddDepartureDatesDto {
    
    @Schema(description = "Список дат отправления в формате yyyy-MM-dd HH:mm", 
            example = "[\"2025-08-01 09:00\", \"2025-08-03 14:30\"]")
    private List<String> departureDates;
}
