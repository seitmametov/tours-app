package com.devbaktiyarov.tours_app.service;

import com.devbaktiyarov.tours_app.dto.BookingRequestDto;
import com.devbaktiyarov.tours_app.dto.BookingResponseDto;
import com.devbaktiyarov.tours_app.dto.TourDepartureDateDto;
import java.util.List;

public interface BookingService {
    BookingResponseDto bookTour(BookingRequestDto request, String nickname);

    List<TourDepartureDateDto> getAvailableDates(Long tourId);

    List<BookingResponseDto> getBookingsByUser(String nickname);
}
