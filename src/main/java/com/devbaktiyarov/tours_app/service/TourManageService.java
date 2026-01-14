package com.devbaktiyarov.tours_app.service;

import com.devbaktiyarov.tours_app.dto.AddDepartureDatesDto;
import com.devbaktiyarov.tours_app.dto.CreateTourDto;
import com.devbaktiyarov.tours_app.dto.UpdateTourDto;

public interface TourManageService {
    CreateTourDto createTour(CreateTourDto dto, String nickname);
    void updateTour(Long id, UpdateTourDto dto);
    void addDepartureDates(Long tourId, AddDepartureDatesDto dto);
}
