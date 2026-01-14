package com.devbaktiyarov.tours_app.dto;

import lombok.Data;

@Data
public class BookingRequestDto {
    private Long tourId;
    private String selectedDate; 
    private Integer numberOfPeople;
    private String promoCode;
}
