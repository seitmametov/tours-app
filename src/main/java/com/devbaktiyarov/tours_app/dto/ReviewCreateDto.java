package com.devbaktiyarov.tours_app.dto;

import lombok.Data;

@Data
public class ReviewCreateDto {
    private String comment;
    private Float rating;

}