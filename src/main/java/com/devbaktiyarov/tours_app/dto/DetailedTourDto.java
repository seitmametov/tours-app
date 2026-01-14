package com.devbaktiyarov.tours_app.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.devbaktiyarov.tours_app.constant.Difficulty;
import com.devbaktiyarov.tours_app.constant.Region;

@Data
public class DetailedTourDto {
   private Long id;
    private String title;
    private String description;
    private String author;
    private String image;
    private BigDecimal price;
    private Short tourDuration;
    private Double rating;
    private Integer placesLeft;
    private Region region;
    private List<LocalDate> departureDates;
    private String meetingPoint;
    private Difficulty difficulty;
    private Byte minAge;
    private Short groupSize;
}

