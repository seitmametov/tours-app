package com.devbaktiyarov.tours_app.service;

import com.devbaktiyarov.tours_app.dto.DetailedTourDto;
import com.devbaktiyarov.tours_app.dto.TourDto;
import com.devbaktiyarov.tours_app.dto.TourFilterDto;
import java.util.List;


public interface TourService {
    TourDto getTourById(Long id);
    Object getAllTours(Integer page, Integer size, String sort);
    List<TourDto> getFilteredTours(TourFilterDto filterDto);
    List<TourDto> getIndividualTours();
    DetailedTourDto getDetailedTourById(Long id);
}
