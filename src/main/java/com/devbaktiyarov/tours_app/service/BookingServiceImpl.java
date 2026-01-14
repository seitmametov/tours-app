package com.devbaktiyarov.tours_app.service;

import com.devbaktiyarov.tours_app.dto.BookingRequestDto;
import com.devbaktiyarov.tours_app.dto.BookingResponseDto;
import com.devbaktiyarov.tours_app.dto.TourDepartureDateDto;
import com.devbaktiyarov.tours_app.entity.Booking;
import com.devbaktiyarov.tours_app.entity.PromoCode;
import com.devbaktiyarov.tours_app.entity.Tour;
import com.devbaktiyarov.tours_app.entity.TourDepartureDate;
import com.devbaktiyarov.tours_app.entity.User;
import com.devbaktiyarov.tours_app.mapper.BookingMapper;
import com.devbaktiyarov.tours_app.repository.BookingRespository;
import com.devbaktiyarov.tours_app.repository.PromoCodeRepository;
import com.devbaktiyarov.tours_app.repository.TourDepartureDateRepository;
import com.devbaktiyarov.tours_app.repository.TourRepository;
import com.devbaktiyarov.tours_app.repository.UserRepository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRespository bookingRepository;
    private final UserRepository userRepository;
    private final TourRepository tourRepository;
    private final PromoCodeRepository promoCodeRepository;
    private final TourDepartureDateRepository departureDateRepository;
    private final BookingMapper bookingMapper;

    @Override
    public BookingResponseDto bookTour(BookingRequestDto dto, String nickname) {
        User user = userRepository.findByNickname(nickname)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        Tour tour = tourRepository.findById(dto.getTourId())
                .orElseThrow(() -> new IllegalArgumentException("Tour not found"));

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime selectedDateTime = LocalDateTime.parse(dto.getSelectedDate(), formatter);

        TourDepartureDate departureDate = departureDateRepository
                .findByTourIdAndDepartureDateTime(dto.getTourId(), selectedDateTime)
                .orElseThrow(() -> new IllegalArgumentException("Date not found for this tour"));

        if (departureDate.getPlacesLeft() < dto.getNumberOfPeople()) {
            throw new IllegalArgumentException("Not enough places available");
        }

        BigDecimal pricePerPerson = tour.getPrice();
        BigDecimal totalPrice = pricePerPerson.multiply(BigDecimal.valueOf(dto.getNumberOfPeople()));

        if (dto.getPromoCode() != null && !dto.getPromoCode().isEmpty()) {
            PromoCode promoCode = promoCodeRepository.findByCode(dto.getPromoCode())
                    .filter(PromoCode::isActive)
                    .orElseThrow(() -> new IllegalArgumentException("Invalid or inactive promo code"));

            LocalDateTime now = LocalDateTime.now();
            if (promoCode.getValidFrom().isAfter(now) || promoCode.getValidTo().isBefore(now)) {
                throw new IllegalArgumentException("Promo code is expired or not yet valid");
            }

            BigDecimal discount = BigDecimal.valueOf(promoCode.getDiscountPercent()).divide(BigDecimal.valueOf(100));
            BigDecimal discountAmount = totalPrice.multiply(discount);
            totalPrice = totalPrice.subtract(discountAmount);
        }

        departureDate.setPlacesLeft(departureDate.getPlacesLeft() - dto.getNumberOfPeople());
        departureDateRepository.save(departureDate);

        Booking booking = new Booking();
        booking.setNumberOfPeople(dto.getNumberOfPeople());
        booking.setCreatedAt(LocalDateTime.now());
        booking.setUser(user);
        booking.setTour(tour);
        booking.setPrice(totalPrice);
        booking.setSelectedDate(selectedDateTime);
        booking.setDepartureDate(departureDate);

        return bookingMapper.toResponseDto(bookingRepository.save(booking));
    }

    @Override
    public List<BookingResponseDto> getBookingsByUser(String nickname) {
        List<Booking> bookings = bookingRepository.findByUserNickname(nickname);
        return bookings.stream()
                .map(bookingMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<TourDepartureDateDto> getAvailableDates(Long tourId) {
        List<TourDepartureDate> dates = departureDateRepository.findAllByTourIdAndPlacesLeftGreaterThan(tourId, 0);
        return bookingMapper.toTourDepartureDateDtoList(dates);
    }

}