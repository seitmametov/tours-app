package com.devbaktiyarov.tours_app.dto;

import com.devbaktiyarov.tours_app.constant.Difficulty;
import com.devbaktiyarov.tours_app.constant.Region;

import lombok.Data;

@Data
public class TourFilterDto {        
    private Boolean oneDay;
    private Boolean longTerm;
    private Boolean guideIncluded;
    private Boolean withAccommodation;
    private Boolean withFood;
    private Boolean smallGroup;
    private Boolean bigGroup;
    private Difficulty difficulty;
    private Region region;
}
