package com.devbaktiyarov.tours_app.service;

import com.devbaktiyarov.tours_app.dto.DetailedTourDto;
import com.devbaktiyarov.tours_app.dto.TourDto;
import com.devbaktiyarov.tours_app.dto.TourFilterDto;
import com.devbaktiyarov.tours_app.entity.Tour;
import com.devbaktiyarov.tours_app.exception.TourNotFoundException;
import com.devbaktiyarov.tours_app.mapper.DetailedTourMapper;
import com.devbaktiyarov.tours_app.mapper.TourMapper;
import com.devbaktiyarov.tours_app.repository.TourRepository;
import com.devbaktiyarov.tours_app.repository.specification.TourSpecification;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TourServiceImpl implements TourService {

    private final TourRepository tourRepository;
    private final TourMapper tourMapper;
    private final DetailedTourMapper detailedTourMapper;

    @Override
    public Object getAllTours(Integer page, Integer size, String sort) {
        if (page != null && size != null) {
            String[] sortParams = (sort != null) ? sort.split(",") : new String[] { "id", "ASC" };
            Sort sorting = Sort.by(Sort.Order.by(sortParams[0])
                    .with(Sort.Direction.fromString(sortParams[1])));
            Pageable pageable = PageRequest.of(page, size, sorting);
            Page<Tour> pageResult = tourRepository.findAll(pageable);

            if (pageResult.isEmpty()) {
                throw new TourNotFoundException("No tours found for the given page and size");
            }
            return pageResult.stream()
                    .map(tourMapper::toDto)
                    .collect(Collectors.toList());
        } else {
            List<Tour> tours = tourRepository.findAll();
            if (tours.isEmpty()) {
                throw new TourNotFoundException("No tours available");
            }
            return tours.stream()
                    .map(tourMapper::toDto)
                    .collect(Collectors.toList());
        }
    }

    @Override
    public TourDto getTourById(Long id) {
        return tourRepository.findById(id)
                .map(tourMapper::toDto)
                .orElseThrow(() -> new TourNotFoundException("Tour with id " + id + " not found"));
    }

    @Override
    public List<TourDto> getFilteredTours(TourFilterDto filterDto) {
        return Optional.ofNullable(tourRepository.findAll(TourSpecification.withFilters(filterDto)))
                .filter(list -> !list.isEmpty())
                .map(list -> list.stream()
                        .map(tourMapper::toDto)
                        .collect(Collectors.toList()))
                .orElseThrow(() -> new TourNotFoundException("No tours found matching the filter criteria"));
    }

    @Override
    public List<TourDto> getIndividualTours() {
        return Optional.ofNullable(tourRepository.findByMaxGroupSize((short) 1))
                .filter(list -> !list.isEmpty())
                .map(list -> list.stream()
                        .map(tourMapper::toDto)
                        .collect(Collectors.toList()))
                .orElseThrow(() -> new TourNotFoundException("No individual tours found"));
    }

    @Override
    public DetailedTourDto getDetailedTourById(Long id) {
        return tourRepository.findById(id)
                .map(detailedTourMapper::toDto)
                .orElseThrow(() -> new TourNotFoundException("Tour with id " + id + " not found"));
    }
}
