package com.devbaktiyarov.tours_app.mapper;

import com.devbaktiyarov.tours_app.dto.ContactRequestDto;
import com.devbaktiyarov.tours_app.entity.ContactRequest;

public class ContactRequestMapper {

    public static ContactRequest toEntity(ContactRequestDto dto) {
        ContactRequest entity = new ContactRequest();
        entity.setFullName(dto.getFullName());
        entity.setPhoneNumber(dto.getPhoneNumber());
        entity.setEmail(dto.getEmail());
        entity.setComment(dto.getComment());
        return entity;
    }

    public static ContactRequestDto toDTO(ContactRequest entity) {
        ContactRequestDto dto = new ContactRequestDto();
        dto.setFullName(entity.getFullName());
        dto.setPhoneNumber(entity.getPhoneNumber());
        dto.setEmail(entity.getEmail());
        dto.setComment(entity.getComment());
        return dto;
    }
}

