package com.devbaktiyarov.tours_app.repository;

import com.devbaktiyarov.tours_app.entity.TourDepartureDate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TourDepartureDateRepository extends JpaRepository<TourDepartureDate, Long> {
    Optional<TourDepartureDate> findByTourIdAndDepartureDateTime(Long tourId, LocalDateTime departureDateTime);
    List<TourDepartureDate> findAllByTourIdAndPlacesLeftGreaterThan(Long tourId, Integer placesLeft);
}
