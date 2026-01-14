package com.devbaktiyarov.tours_app.service;

import com.devbaktiyarov.tours_app.constant.RoleName;
import com.devbaktiyarov.tours_app.dto.GuideDetailsDto;
import com.devbaktiyarov.tours_app.mapper.GuideDetailsMapper;
import com.devbaktiyarov.tours_app.repository.GuideDetailsRepository;

import lombok.RequiredArgsConstructor;

import java.util.stream.Collectors;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GuideServiceImpl implements GuideService {
    private final GuideDetailsRepository guideRepository;
    private final GuideDetailsMapper guideDetailsMapper;

    @Override
    public Object getAllGuides(Integer page, Integer size, String sort) {
        if (page != null && size != null) {
            String[] sortParams = sort.split(",");
            Sort.Direction direction = Sort.Direction.fromString(sortParams[1]);
            Sort sorting = Sort.by(Sort.Order.by(sortParams[0]).with(direction));
            Pageable pageable = PageRequest.of(page, size, sorting);

            return guideRepository.findByUserRole(RoleName.ROLE_GUIDE.name(), pageable)
                    .map(guideDetailsMapper::toDto);
        } else {
            return guideRepository.findAllByUserRole(RoleName.ROLE_GUIDE.name())
                    .stream()
                    .map(guideDetailsMapper::toDto)
                    .collect(Collectors.toList());
        }
    }

    @Override
    public GuideDetailsDto getGuideById(Long id) {
        return guideRepository.findById(id)
                .map(guideDetailsMapper::toDto)
                .orElseThrow(() -> new IllegalArgumentException("Guide not found with id: " + id));
    }

    @Override
    public GuideDetailsDto getGuideByNickname(String nickname) {
        return guideRepository.findByUserNickname(nickname)
                .map(guideDetailsMapper::toDto)
                .orElseThrow(() -> new IllegalArgumentException("Guide not found with nickname: " + nickname));

    }
}
