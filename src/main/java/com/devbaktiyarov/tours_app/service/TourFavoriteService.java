package com.devbaktiyarov.tours_app.service;

import com.devbaktiyarov.tours_app.dto.TourDto;
import com.devbaktiyarov.tours_app.entity.User;

import java.util.Set;

public interface TourFavoriteService {
    void addToFavorites(User user, Long tourId);
    void removeFromFavorites(User user, Long tourId);
    Set<TourDto> getFavorites(User user);
}
