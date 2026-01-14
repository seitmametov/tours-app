package com.devbaktiyarov.tours_app.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.devbaktiyarov.tours_app.entity.GuideRating;

@Repository
public interface GuideRatingRepository extends JpaRepository<GuideRating, Long> {
    Optional<GuideRating>  findByUserIdAndGuideId(Long userId, Long guideId);
    Optional<GuideRating> findByGuideId(Long guideId);
}
