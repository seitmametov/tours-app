package com.devbaktiyarov.tours_app.dto;


import lombok.Data;

@Data
public class GuideDetailsDto {
    private Long id;
    private String name;
    private String image;
    private Double rating;
    private Integer reviews;
    private Integer experience;
    private String description;
}
