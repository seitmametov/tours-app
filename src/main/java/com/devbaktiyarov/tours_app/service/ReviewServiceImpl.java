package com.devbaktiyarov.tours_app.service;

import org.springframework.stereotype.Service;
import com.devbaktiyarov.tours_app.dto.ReviewCreateDto;
import com.devbaktiyarov.tours_app.dto.ReviewDto;
import com.devbaktiyarov.tours_app.entity.Review;
import com.devbaktiyarov.tours_app.entity.User;
import com.devbaktiyarov.tours_app.mapper.ReviewMapper;
import com.devbaktiyarov.tours_app.repository.ReviewRepository;
import com.devbaktiyarov.tours_app.repository.UserRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;

    public ReviewServiceImpl(ReviewRepository reviewRepository, UserRepository userRepository) {
        this.reviewRepository = reviewRepository;
        this.userRepository = userRepository;
    }

    @Override
    public List<ReviewDto> getAllReviews() {
        List<ReviewDto> reviews = reviewRepository.findAll().stream()
                .map(ReviewMapper::toDto)
                .collect(Collectors.toList());
        return reviews;
    }

    @Override
    public ReviewDto addReview(ReviewCreateDto reviewDto, String nickname) {

        User user = userRepository.findByNickname(nickname)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        Review review = ReviewMapper.toEntity(reviewDto);
        review.setUser(user);
        Review savedReview = reviewRepository.save(review);
        return ReviewMapper.toDto(savedReview);
    }

}
