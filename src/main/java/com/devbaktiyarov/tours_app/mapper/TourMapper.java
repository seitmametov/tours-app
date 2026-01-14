package com.devbaktiyarov.tours_app.mapper;

import com.devbaktiyarov.tours_app.dto.TourDto;
import com.devbaktiyarov.tours_app.entity.Tour;
import com.devbaktiyarov.tours_app.entity.TourDepartureDate;
import com.devbaktiyarov.tours_app.util.ImageUrlUtil;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TourMapper {


    private final ImageUrlUtil imageUrlUtil;

    public TourDto toDto(Tour tour) {
        if (tour == null) {
            return null;
        }

        TourDto dto = new TourDto();

        dto.setId(tour.getId());
        dto.setTitle(tour.getTitle());
        dto.setPrice(tour.getPrice());
        dto.setTourDuration(tour.getDuration());
        dto.setAuthor(tour.getAuthor().getNickname());

        List<LocalDate> formattedDates = tour.getDepartureDates().stream()
                .map(TourDepartureDate::getDepartureDateTime)
                .map(dateTime -> dateTime.toLocalDate())
                .collect(Collectors.toList());
        dto.setDepartureDates(formattedDates);
        
        dto.setImage(imageUrlUtil.buildImageUrl(tour.getImageName()));

        dto.setPlacesLeft(tour.getMaxGroupSize());
        dto.setRating(tour.getAverageRating());
        dto.setRegion(tour.getRegion());

        return dto;
    }
}
