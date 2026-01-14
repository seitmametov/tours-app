package com.devbaktiyarov.tours_app.mapper;

import com.devbaktiyarov.tours_app.dto.DetailedTourDto;
import com.devbaktiyarov.tours_app.entity.Tour;
import com.devbaktiyarov.tours_app.entity.TourDepartureDate;
import com.devbaktiyarov.tours_app.util.ImageUrlUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class DetailedTourMapper {

    private final ImageUrlUtil imageUrlUtil;

    public DetailedTourDto toDto(Tour tour) {
        if (tour == null) {
            return null;
        }

        DetailedTourDto dto = new DetailedTourDto();

        dto.setId(tour.getId());
        dto.setTitle(tour.getTitle());
        dto.setDescription(tour.getDescription());
        dto.setImage(imageUrlUtil.buildImageUrl(tour.getImageName()));
        dto.setRating(tour.getAverageRating());

        List<java.time.LocalDate> departureDates = tour.getDepartureDates().stream()
                .map(TourDepartureDate::getDepartureDateTime)
                .map(dateTime -> dateTime.toLocalDate())
                .collect(Collectors.toList());
        dto.setDepartureDates(departureDates);

        dto.setMeetingPoint(tour.getMeetingPoint());
        dto.setTourDuration(tour.getDuration());
        dto.setDifficulty(tour.getDifficulty());
        dto.setPrice(tour.getPrice());
        dto.setMinAge(tour.getAgeLimit());
        dto.setGroupSize(tour.getMaxGroupSize());
        dto.setRegion(tour.getRegion());
        dto.setPlacesLeft(tour.getPlacesLeft());
        return dto;
    }
}
