package com.devbaktiyarov.tours_app.controller;

import com.devbaktiyarov.tours_app.dto.BookingRequestDto;
import com.devbaktiyarov.tours_app.dto.BookingResponseDto;
import com.devbaktiyarov.tours_app.dto.TourDepartureDateDto;
import com.devbaktiyarov.tours_app.entity.User;
import com.devbaktiyarov.tours_app.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/api/bookings") 
@RequiredArgsConstructor
@Tag(name = "API бронирования туров", description = "Управление бронированием туров")
public class BookingContoller {
    private final BookingService bookingService;

    @Operation(summary = "Забронировать тур")
    @ApiResponse(responseCode = "201", description = "Бронирование успешно создано")
    @PostMapping
    public ResponseEntity<BookingResponseDto> createBooking(@AuthenticationPrincipal User currentUser,
                                                            @RequestBody BookingRequestDto dto) {
        BookingResponseDto responseDto = bookingService.bookTour(dto,currentUser.getNickname());
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }

    @Operation(summary = "Получить доступные даты для тура")
    @ApiResponse(responseCode = "200", description = "Список доступных дат успешно получен")
    @GetMapping("/available-dates/{tourId}")
    public ResponseEntity<List<TourDepartureDateDto>> getAvailableDates(@PathVariable Long tourId) {
        List<TourDepartureDateDto> dtoList = bookingService.getAvailableDates(tourId);
        return ResponseEntity.ok(dtoList);
    }

    @Operation(summary = "Получить бронирования пользователя")
    @ApiResponse(responseCode = "200", description = "Список бронирований успешно получен")
    @GetMapping("/user")
    public ResponseEntity<List<BookingResponseDto>> getUserBookings(@AuthenticationPrincipal User currentUser) {
        List<BookingResponseDto> bookings = bookingService.getBookingsByUser(currentUser.getNickname());
        return ResponseEntity.ok(bookings);
    }

}
