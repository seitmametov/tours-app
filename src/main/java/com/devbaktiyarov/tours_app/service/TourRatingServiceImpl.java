package com.devbaktiyarov.tours_app.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.devbaktiyarov.tours_app.dto.TourRatingDto;
import com.devbaktiyarov.tours_app.entity.Tour;
import com.devbaktiyarov.tours_app.entity.TourRating;
import com.devbaktiyarov.tours_app.entity.User;
import com.devbaktiyarov.tours_app.mapper.TourRatingMapper;
import com.devbaktiyarov.tours_app.repository.TourRatingRepository;
import com.devbaktiyarov.tours_app.repository.TourRepository;
import com.devbaktiyarov.tours_app.repository.UserRepository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TourRatingServiceImpl extends AbstractRatingService<Tour, TourRating> {

    private final TourRatingRepository tourRatingRepository;
    private final TourRepository tourRepository;
    private final UserRepository userRepository;
    private final TourRatingMapper tourRatingMapper;

    @Override
    protected Optional<TourRating> findRatingByUserAndEntity(Long userId, Long tourId) {
        return tourRatingRepository.findByUserIdAndTourId(userId, tourId);
    }

    @Override
    protected TourRating createNewRating(User user, Tour tour, int rating, String comment) {
        TourRating ratingEntity = new TourRating();
        ratingEntity.setUser(user);
        ratingEntity.setTour(tour);
        ratingEntity.setRating(rating);
        ratingEntity.setComment(comment);
        return ratingEntity;
    }

    @Override
    protected void saveRating(TourRating rating) {
        tourRatingRepository.save(rating);
    }

    @Override
    protected Tour findEntityById(Long tourId) {
        return tourRepository.findById(tourId)
                .orElseThrow(() -> new IllegalArgumentException("Tour not found"));
    }

    @Override
    protected double getAverageRating(Tour tour) {
        return tour.getAverageRating();
    }

    @Override
    protected int getRatingCount(Tour tour) {
        return tour.getRatingCount();
    }

    @Override
    protected void setAverageRating(Tour tour, double average) {
        tour.setAverageRating(average);
    }

    @Override
    protected void setRatingCount(Tour tour, int count) {
        tour.setRatingCount(count);
    }

    @Override
    protected void saveEntity(Tour tour) {
        tourRepository.save(tour);
    }

    @Override
    protected User findUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
    }

    @Override
    protected int getRatingValue(TourRating rating) {
        return rating.getRating();
    }

    @Override
    protected void updateRating(TourRating rating, int newValue, String newComment) {
        rating.setRating(newValue);
        rating.setComment(newComment);
    }

    @Override
    protected List<TourRating> getRatings() {
        return tourRatingRepository.findAll();
    }

    public List<TourRatingDto> getTourRatings() {
        return getRatings().stream()
                .map(tourRatingMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<TourRatingDto> getRatingsByTourId(Long tourId) {
        return tourRatingRepository.findByTourId(tourId).stream()
                .map(tourRatingMapper::toDto)
                .collect(Collectors.toList());
    }

}
