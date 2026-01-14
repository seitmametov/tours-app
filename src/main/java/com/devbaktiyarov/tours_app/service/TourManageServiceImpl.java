package com.devbaktiyarov.tours_app.service;

import com.devbaktiyarov.tours_app.dto.AddDepartureDatesDto;
import com.devbaktiyarov.tours_app.dto.CreateTourDto;
import com.devbaktiyarov.tours_app.dto.UpdateTourDto;
import com.devbaktiyarov.tours_app.entity.Tour;
import com.devbaktiyarov.tours_app.entity.TourDepartureDate;
import com.devbaktiyarov.tours_app.entity.User;
import com.devbaktiyarov.tours_app.exception.TourNotFoundException;
import com.devbaktiyarov.tours_app.mapper.TourCreateMapper;
import com.devbaktiyarov.tours_app.mapper.TourDepartureDateMapper;
import com.devbaktiyarov.tours_app.mapper.TourUpdateMapper;
import com.devbaktiyarov.tours_app.repository.TourRepository;
import com.devbaktiyarov.tours_app.repository.UserRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class TourManageServiceImpl implements TourManageService {

    private final TourRepository tourRepository;
    private final UserRepository userRepository;
    private final ImageStorageService imageStorageService;
    private final TourCreateMapper createTourMapper;
    private final TourUpdateMapper tourUpdateMapper;
    private final TourDepartureDateMapper departureDateMapper;

    @Override
    public CreateTourDto createTour(CreateTourDto dto, String nickname) {
        User author = userRepository.findByNickname(nickname)
                .orElseThrow(() -> new RuntimeException("User not found: " + nickname));

        MultipartFile image = dto.getImage();
        String imageName = imageStorageService.uploadFile(image);

        Tour tour = createTourMapper.toEntity(dto);
        tour.setImageName(imageName);
        tour.setAuthor(author);

        var tourDto = tourRepository.save(tour);
        return createTourMapper.toDto(tourDto);
    }

    @Override
    public void updateTour(Long id, UpdateTourDto dto) {
        Tour tour = tourRepository.findById(id)
                .orElseThrow(() -> new TourNotFoundException("Tour not found with id: " + id));

        tourUpdateMapper.updateTourFromDto(dto, tour);
        if (dto.getImage() != null && !dto.getImage().isEmpty()) {
            String newImageName = imageStorageService.uploadFile(dto.getImage());
            tour.setImageName(newImageName);
        }

        tourRepository.save(tour);
    }

    @Override
    public void addDepartureDates(Long tourId, AddDepartureDatesDto dto) {
        Tour tour = tourRepository.findById(tourId)
                .orElseThrow(() -> new TourNotFoundException("Tour not found with id: " + tourId));

        List<TourDepartureDate> newDates = departureDateMapper.toEntities(dto, tour);
        tour.getDepartureDates().addAll(newDates);

        tourRepository.save(tour);
    }

}
