package com.devbaktiyarov.tours_app.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.devbaktiyarov.tours_app.dto.GuideRatingDto;
import com.devbaktiyarov.tours_app.entity.GuideDetails;
import com.devbaktiyarov.tours_app.entity.GuideRating;
import com.devbaktiyarov.tours_app.entity.User;
import com.devbaktiyarov.tours_app.mapper.GuideRatingMapper;
import com.devbaktiyarov.tours_app.repository.GuideDetailsRepository;
import com.devbaktiyarov.tours_app.repository.GuideRatingRepository;
import com.devbaktiyarov.tours_app.repository.UserRepository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GuideRatingServiceImpl extends AbstractRatingService<GuideDetails, GuideRating> {

    private final GuideRatingRepository guideRatingRepository;
    private final GuideDetailsRepository guideRepository;
    private final UserRepository userRepository;
    private final GuideRatingMapper guideRatingMapper;

    @Override
    protected Optional<GuideRating> findRatingByUserAndEntity(Long userId, Long guideId) {

        return guideRatingRepository.findByUserIdAndGuideId(userId, guideId);
    }

    

    @Override
    public void addOrUpdateRating(Long userId, Long entityId, int rating, String comment) {
        var guide = guideRepository.findById(entityId)
                .orElseThrow(() -> new IllegalArgumentException("Guide not found"));
        if(guide.getUser().getId() == userId) {
            throw new IllegalArgumentException("User does not own this guide");
        }
        super.addOrUpdateRating(userId, entityId, rating, comment);
    }



    @Override
    protected GuideRating createNewRating(User user, GuideDetails guide, int rating, String comment) {
        GuideRating ratingEntity = new GuideRating();
        ratingEntity.setUser(user);
        ratingEntity.setGuide(guide);
        ratingEntity.setRating(rating);
        ratingEntity.setComment(comment);
        return ratingEntity;
    }

    @Override
    protected void saveRating(GuideRating rating) {
        guideRatingRepository.save(rating);
    }

    @Override
    protected GuideDetails findEntityById(Long guideId) {
        return guideRepository.findById(guideId)
                .orElseThrow(() -> new IllegalArgumentException("Guide not found"));
    }

    @Override
    protected double getAverageRating(GuideDetails guide) {
        return guide.getAverageRating();
    }

    @Override
    protected int getRatingCount(GuideDetails guide) {
        return guide.getRatingCount();
    }

    @Override
    protected void setAverageRating(GuideDetails guide, double average) {
        guide.setAverageRating(average);
    }

    @Override
    protected void setRatingCount(GuideDetails guide, int count) {
        guide.setRatingCount(count);
    }

    @Override
    protected void saveEntity(GuideDetails guide) {
        guideRepository.save(guide);
    }

    @Override
    protected User findUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
    }

    @Override
    protected int getRatingValue(GuideRating rating) {
        return rating.getRating();
    }

    @Override
    protected void updateRating(GuideRating rating, int newValue, String newComment) {
        rating.setRating(newValue);
        rating.setComment(newComment);
    }

    @Override
    protected List<GuideRating> getRatings() {
        return guideRatingRepository.findAll();
    }

    public List<GuideRatingDto> getGuideRatings() {
        return getRatings().stream()
                .map(guideRatingMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<GuideRatingDto> getRatingsByGuideId(Long guideId) {
        return guideRatingRepository.findByGuideId(guideId).stream()
                .map(guideRatingMapper::toDto)
                .collect(Collectors.toList());
    }
}
