package com.devbaktiyarov.tours_app.service;

import com.devbaktiyarov.tours_app.dto.ContactRequestDto;
import java.util.List;

public interface ContactRequestService {
    ContactRequestDto save(ContactRequestDto dto);
    List<ContactRequestDto> findAll();
}
