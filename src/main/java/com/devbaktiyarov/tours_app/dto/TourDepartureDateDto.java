package com.devbaktiyarov.tours_app.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class TourDepartureDateDto {
    private Long id;
    private LocalDateTime departureDateTime;
    private Integer placesLeft;
    private Long tourId;
}

