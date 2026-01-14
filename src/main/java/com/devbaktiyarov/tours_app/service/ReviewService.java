package com.devbaktiyarov.tours_app.service;

import com.devbaktiyarov.tours_app.dto.ReviewCreateDto;
import com.devbaktiyarov.tours_app.dto.ReviewDto;
import java.util.List;

public interface ReviewService {
    List<ReviewDto> getAllReviews();
    ReviewDto addReview(ReviewCreateDto reviewDto, String nickrname);
}
