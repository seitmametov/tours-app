package com.devbaktiyarov.tours_app.dto;

import lombok.Data;

@Data
public class RatingRequest {
    private int rating;
    private String comment;
}