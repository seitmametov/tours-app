package com.devbaktiyarov.tours_app.repository;

import com.devbaktiyarov.tours_app.entity.TourPhoto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TourPhotoRepasitory extends JpaRepository<TourPhoto, Long> {
    List<TourPhoto> findByTourId(Long tourId);

}
