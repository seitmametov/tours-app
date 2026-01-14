package com.devbaktiyarov.tours_app.mapper;

import com.devbaktiyarov.tours_app.dto.PromoCodeDto;
import com.devbaktiyarov.tours_app.entity.PromoCode;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.springframework.stereotype.Component;

@Component
public class PromoCodeMapper {    
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public PromoCode toEntity(PromoCodeDto dto) {
        PromoCode promoCode = new PromoCode();
        promoCode.setCode(dto.getCode());
        promoCode.setDiscountPercent(dto.getDiscountPercent());
        promoCode.setValidFrom(LocalDateTime.parse(dto.getValidFrom(), FORMATTER));
        promoCode.setValidTo(LocalDateTime.parse(dto.getValidTo(), FORMATTER));
        return promoCode;
    }

    public PromoCodeDto toDto(PromoCode promoCode) {
        PromoCodeDto dto = new PromoCodeDto();
        dto.setId(promoCode.getId());
        dto.setCode(promoCode.getCode());
        dto.setDiscountPercent(promoCode.getDiscountPercent());
        dto.setValidFrom(promoCode.getValidFrom().format(FORMATTER));
        dto.setValidTo(promoCode.getValidTo().format(FORMATTER));
        dto.setActive(promoCode.isActive());
        return dto;
    }

}
