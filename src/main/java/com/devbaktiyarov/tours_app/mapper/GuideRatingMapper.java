package com.devbaktiyarov.tours_app.mapper;

import com.devbaktiyarov.tours_app.dto.GuideRatingDto;
import com.devbaktiyarov.tours_app.entity.GuideRating;
import org.springframework.stereotype.Component;

@Component
public class GuideRatingMapper {
    public GuideRatingDto toDto(GuideRating rating) {
        GuideRatingDto dto = new GuideRatingDto();
        dto.setId(rating.getId());
        dto.setRating(rating.getRating());
        dto.setComment(rating.getComment());
        dto.setName(rating.getUser().getNickname());
        return dto;
    }
}
