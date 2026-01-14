package com.devbaktiyarov.tours_app.service;

import com.devbaktiyarov.tours_app.dto.TourDto;
import com.devbaktiyarov.tours_app.entity.Tour;
import com.devbaktiyarov.tours_app.entity.User;
import com.devbaktiyarov.tours_app.mapper.TourMapper;
import com.devbaktiyarov.tours_app.repository.TourRepository;
import com.devbaktiyarov.tours_app.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TourFavoriteServiceImpl implements TourFavoriteService {

    private final UserRepository userRepository;
    private final TourRepository tourRepository;
    private final TourMapper tourMapper;


    @Override
    public void addToFavorites(User user, Long tourId) {
        Tour tour = tourRepository.findById(tourId)
                .orElseThrow(() -> new EntityNotFoundException("Tour not found"));
        user.getFavoriteTours().add(tour);
        userRepository.save(user);
    }

    @Override
    public void removeFromFavorites(User user, Long tourId) {
        Tour tour = tourRepository.findById(tourId)
                .orElseThrow(() -> new EntityNotFoundException("Tour not found"));
        user.getFavoriteTours().remove(tour);
        userRepository.save(user);
    }

    @Override
    public Set<TourDto> getFavorites(User user) {
        user = userRepository.findById(user.getId())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        return user.getFavoriteTours().stream()
                .map(tourMapper::toDto)
                .collect(Collectors.toSet());
    }
}
