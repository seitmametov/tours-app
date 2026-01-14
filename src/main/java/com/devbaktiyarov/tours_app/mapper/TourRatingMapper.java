package com.devbaktiyarov.tours_app.mapper;

import com.devbaktiyarov.tours_app.dto.TourRatingDto;
import com.devbaktiyarov.tours_app.entity.TourRating;
import org.springframework.stereotype.Component;

@Component
public class TourRatingMapper {

    public TourRatingDto toDto(TourRating rating) {
        TourRatingDto dto = new TourRatingDto();
        dto.setId(rating.getId());
        dto.setRating(rating.getRating());
        dto.setComment(rating.getComment());
        dto.setName(rating.getUser().getNickname());
        return dto;
    }
}
