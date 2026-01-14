package com.devbaktiyarov.tours_app.mapper;

import com.devbaktiyarov.tours_app.constant.PaymentStatus;
import com.devbaktiyarov.tours_app.dto.BookingRequestDto;
import com.devbaktiyarov.tours_app.dto.BookingResponseDto;
import com.devbaktiyarov.tours_app.dto.TourDepartureDateDto;
import com.devbaktiyarov.tours_app.entity.Booking;
import com.devbaktiyarov.tours_app.entity.TourDepartureDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

@Component
public class BookingMapper {
    private static final DateTimeFormatter PARSER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public Booking toBookingEntity(BookingRequestDto dto) {
        if (dto == null) {
            return null;
        }
        Booking booking = new Booking();
        booking.setNumberOfPeople(dto.getNumberOfPeople());
        booking.setCreatedAt(LocalDateTime.now());
        return booking;
    }

    public BookingResponseDto toResponseDto(Booking booking) {
        if (booking == null) {
            return null;
        }
        BookingResponseDto responseDto = new BookingResponseDto();
        responseDto.setId(booking.getId());
        responseDto.setTourId(booking.getTour() != null ? booking.getTour().getId() : null);
        responseDto.setUserId(booking.getUser() != null ? booking.getUser().getId() : null);
        responseDto.setPrice(booking.getPrice());
        responseDto.setSelectedDate(booking.getSelectedDate() != null ? booking.getSelectedDate().format(PARSER) : null);
        responseDto.setNumberOfPeople(booking.getNumberOfPeople());
        responseDto.setStatus(PaymentStatus.COMPLETED.name());
        return responseDto;
    }


    public List<TourDepartureDateDto> toTourDepartureDateDtoList(List<TourDepartureDate> entities) {
    return entities.stream().map(d -> {
        TourDepartureDateDto dto = new TourDepartureDateDto();
        dto.setId(d.getId());
        dto.setDepartureDateTime(d.getDepartureDateTime());
        dto.setPlacesLeft(d.getPlacesLeft());
        dto.setTourId(d.getTour() != null ? d.getTour().getId() : null);
        return dto;
    }).collect(Collectors.toList());
}

}