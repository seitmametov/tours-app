package com.devbaktiyarov.tours_app.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class BookingResponseDto {
    private Long id;
    private Long tourId;
    private Long userId;
    private String selectedDate;
    private Integer numberOfPeople;
    private BigDecimal price;
    private String status;
}
