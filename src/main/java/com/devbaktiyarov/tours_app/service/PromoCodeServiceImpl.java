package com.devbaktiyarov.tours_app.service;

import com.devbaktiyarov.tours_app.dto.PromoCodeDto;
import com.devbaktiyarov.tours_app.entity.PromoCode;
import com.devbaktiyarov.tours_app.mapper.PromoCodeMapper;
import com.devbaktiyarov.tours_app.repository.PromoCodeRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class PromoCodeServiceImpl implements PromoCodeService {

    private final PromoCodeRepository promoCodeRepository;
    private final PromoCodeMapper promoCodeMapper;

    public PromoCodeServiceImpl(PromoCodeRepository promoCodeRepository, PromoCodeMapper promoCodeMapper) {
        this.promoCodeRepository = promoCodeRepository;
        this.promoCodeMapper = promoCodeMapper;
    }

    @Override
    public PromoCodeDto createPromoCode(PromoCodeDto promoCodeDto) {
        PromoCode promoCode = promoCodeMapper.toEntity(promoCodeDto);
        promoCode = promoCodeRepository.save(promoCode);
        return promoCodeMapper.toDto(promoCode);
    }

    @Override
    public PromoCodeDto getPromoCodeByCode(String code) {
        return promoCodeRepository.findByCode(code)
                .map(promoCodeMapper::toDto)
                .orElseThrow(() -> {
                    throw new RuntimeException("Promo code not found: " + code);
                });
    }

    @Override
    public List<PromoCodeDto> getAllActivePromoCodes() {
        return promoCodeRepository.findAll().stream()
                .filter(PromoCode::isActive)
                .map(promoCodeMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<PromoCodeDto> getAllPromoCodes() {
        return promoCodeRepository.findAll().stream()
                .map(promoCodeMapper::toDto)
                .collect(Collectors.toList());
    }
    
}
