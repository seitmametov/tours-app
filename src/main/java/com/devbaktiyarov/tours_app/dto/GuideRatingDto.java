package com.devbaktiyarov.tours_app.dto;

import lombok.Data;

@Data
public class GuideRatingDto {
    private Long id;
    private int rating;
    private String comment;
    private String name;
}
