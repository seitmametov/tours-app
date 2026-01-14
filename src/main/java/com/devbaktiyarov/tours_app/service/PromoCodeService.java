package com.devbaktiyarov.tours_app.service;

import com.devbaktiyarov.tours_app.dto.PromoCodeDto;
import java.util.List;

public interface PromoCodeService {
    
    PromoCodeDto createPromoCode(PromoCodeDto promoCodeDto);
    PromoCodeDto getPromoCodeByCode(String code);
    List<PromoCodeDto> getAllActivePromoCodes();
    List<PromoCodeDto> getAllPromoCodes();
}

