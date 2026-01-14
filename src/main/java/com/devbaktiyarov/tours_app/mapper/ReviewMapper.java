package com.devbaktiyarov.tours_app.mapper;


import com.devbaktiyarov.tours_app.dto.ReviewCreateDto;
import com.devbaktiyarov.tours_app.dto.ReviewDto;
import com.devbaktiyarov.tours_app.entity.Review;

public class ReviewMapper {

    public static ReviewDto toDto(Review review) {
        if (review == null) {
            return null;
        }

        ReviewDto dto = new ReviewDto();
        dto.setId(review.getId());
        dto.setRating(review.getRating());
        dto.setComment(review.getComment());
        dto.setName(review.getUser().getName());
        return dto;
    }

    public static Review toEntity(ReviewCreateDto dto) {
        if (dto == null) {
            return null;
        }

        Review review = new Review();
        review.setRating(dto.getRating());
        review.setComment(dto.getComment());
        return review;
    }
}

