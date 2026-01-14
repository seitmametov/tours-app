package com.devbaktiyarov.tours_app.mapper;

import com.devbaktiyarov.tours_app.dto.AddDepartureDatesDto;
import com.devbaktiyarov.tours_app.entity.Tour;
import com.devbaktiyarov.tours_app.entity.TourDepartureDate;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class TourDepartureDateMapper {

    private static final DateTimeFormatter PARSER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public List<TourDepartureDate> toEntities(AddDepartureDatesDto dto, Tour tour) {
        if (dto == null || dto.getDepartureDates() == null) {
            return List.of();
        }

        return dto.getDepartureDates().stream()
                .map(dateStr -> {
                    TourDepartureDate departureDate = new TourDepartureDate();
                    departureDate.setDepartureDateTime(LocalDateTime.parse(dateStr, PARSER));
                    departureDate.setTour(tour);
                    return departureDate;
                })
                .collect(Collectors.toList());
    }
}
