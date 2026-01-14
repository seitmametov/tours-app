package com.devbaktiyarov.tours_app.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.devbaktiyarov.tours_app.dto.ContactRequestDto;
import com.devbaktiyarov.tours_app.entity.ContactRequest;
import com.devbaktiyarov.tours_app.mapper.ContactRequestMapper;
import com.devbaktiyarov.tours_app.repository.ContactRequestRepository;

@Service
public class ContactRequestServiceImpl implements ContactRequestService {

    private final ContactRequestRepository repository;

    public ContactRequestServiceImpl(ContactRequestRepository repository) {
        this.repository = repository;
    }

    @Override
    public ContactRequestDto save(ContactRequestDto dto) {
        ContactRequest entity = ContactRequestMapper.toEntity(dto);
        repository.save(entity);
        return ContactRequestMapper.toDTO(entity);
    }

    @Override
    public List<ContactRequestDto> findAll() {
        List<ContactRequestDto> contactRequests = repository.findAll().stream()
                                    .map(ContactRequestMapper::toDTO)
                                    .collect(Collectors.toList());
        return contactRequests;
    }
}
