package com.devbaktiyarov.tours_app.service;

import com.devbaktiyarov.tours_app.dto.GuideDetailsDto;

public interface GuideService {
    Object getAllGuides(Integer page, Integer size, String sort);
    GuideDetailsDto getGuideById(Long id);
    GuideDetailsDto getGuideByNickname(String nickname);

}
