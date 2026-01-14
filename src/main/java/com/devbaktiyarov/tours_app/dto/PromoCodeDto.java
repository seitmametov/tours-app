package com.devbaktiyarov.tours_app.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PromoCodeDto {
    private Long id;
    private String code;
    private Double discountPercent;
    private String validFrom;
    private String validTo; 
    private Boolean active;
}
