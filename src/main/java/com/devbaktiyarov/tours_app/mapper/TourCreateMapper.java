package com.devbaktiyarov.tours_app.mapper;

import com.devbaktiyarov.tours_app.dto.CreateTourDto;
import com.devbaktiyarov.tours_app.entity.Tour;
import com.devbaktiyarov.tours_app.entity.TourDepartureDate;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

@Component
public class TourCreateMapper {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private static final DateTimeFormatter PARSER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public Tour toEntity(CreateTourDto dto) {
        if (dto == null) {
            return null;
        }
        Tour tour = new Tour();
        tour.setTitle(dto.getTitle());
        tour.setDescription(dto.getDescription());
        tour.setPrice(dto.getPrice());
        tour.setDuration(dto.getDuration());
        tour.setPlacesLeft(dto.getPlacesLeft());
        tour.setMeetingPoint(dto.getMeetingPoint());
        tour.setAgeLimit(dto.getAgeLimit());
        tour.setGuideIncluded(dto.getGuideIncluded());
        tour.setWithAccommodation(dto.getWithAccommodation());
        tour.setWithFood(dto.getWithFood());
        tour.setMaxGroupSize(dto.getMaxGroupSize());
        tour.setDifficulty(dto.getDifficulty());
        tour.setRegion(dto.getRegion());

        if (dto.getDepartureDates() != null) {
            List<TourDepartureDate> departureDates = dto.getDepartureDates().stream()
                .map(dateStr -> {
                    TourDepartureDate d = new TourDepartureDate();
                    LocalDateTime dateTime = LocalDateTime.parse(dateStr, PARSER);
                    d.setDepartureDateTime(dateTime);
                    d.setTour(tour);
                    return d;
                })
                .collect(Collectors.toList());
            tour.setDepartureDates(departureDates);
        }

        return tour;
    }

    public CreateTourDto toDto(Tour tour) {
        if (tour == null) {
            return null;
        }
        CreateTourDto dto = new CreateTourDto();
        dto.setTitle(tour.getTitle());
        dto.setDescription(tour.getDescription());
        dto.setPrice(tour.getPrice());
        dto.setDuration(tour.getDuration());
        dto.setPlacesLeft(tour.getPlacesLeft());
        dto.setMeetingPoint(tour.getMeetingPoint());
        dto.setAgeLimit(tour.getAgeLimit());
        dto.setGuideIncluded(tour.getGuideIncluded());
        dto.setWithAccommodation(tour.getWithAccommodation());
        dto.setWithFood(tour.getWithFood());
        dto.setMaxGroupSize(tour.getMaxGroupSize());
        dto.setDifficulty(tour.getDifficulty());
        dto.setRegion(tour.getRegion());

        if (tour.getDepartureDates() != null) {
            List<String> departureDates = tour.getDepartureDates().stream()
                .map(d -> d.getDepartureDateTime().format(FORMATTER))
                .collect(Collectors.toList());
            dto.setDepartureDates(departureDates);
        }

        return dto;
    }
}
