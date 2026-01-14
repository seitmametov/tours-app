package com.devbaktiyarov.tours_app.mapper;

import com.devbaktiyarov.tours_app.dto.GuideDetailsDto;
import com.devbaktiyarov.tours_app.entity.GuideDetails;
import com.devbaktiyarov.tours_app.entity.User;
import com.devbaktiyarov.tours_app.util.ImageUrlUtil;

import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.time.Period;

import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GuideDetailsMapper {

    private final ImageUrlUtil imageUrlUtil;

    public GuideDetailsDto toDto(GuideDetails guideDetails) {
        if (guideDetails == null) {
            return null;
        }

        GuideDetailsDto dto = new GuideDetailsDto();
        User user = guideDetails.getUser();

        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setRating(guideDetails.getAverageRating());
        dto.setReviews(guideDetails.getRatingCount());
        
        dto.setImage(imageUrlUtil.buildImageUrl(user.getImageName()));

        if (guideDetails.getStartedAt() != null) {
            int experience = Period.between(guideDetails.getStartedAt(), LocalDate.now()).getYears();
            dto.setExperience(experience);
        } else {
            dto.setExperience(0);
        }
        dto.setDescription(guideDetails.getDescription());

        return dto;
    }
}

