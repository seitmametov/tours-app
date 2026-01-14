package com.devbaktiyarov.tours_app.repository;

import com.devbaktiyarov.tours_app.entity.TourRating;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TourRatingRepository extends JpaRepository<TourRating, Long> {
    Optional<TourRating> findByUserIdAndTourId(Long userId, Long tourId);

    Optional<TourRating> findByTourId(Long tourId);
}
