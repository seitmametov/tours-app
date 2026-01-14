package com.devbaktiyarov.tours_app.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.devbaktiyarov.tours_app.dto.PromoCodeDto;
import com.devbaktiyarov.tours_app.entity.User;
import com.devbaktiyarov.tours_app.service.PromoCodeService;
import com.devbaktiyarov.tours_app.service.security.AuthorizationService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/v1/api/promo-codes")
@RequiredArgsConstructor
@Tag(name = "API Промокоды", description = "Управление промокодами")
public class PromoCodeController {
    
    private final PromoCodeService promoCodeService;
    private final AuthorizationService authorizationService;

    @Operation(summary = "Создать промокод", description = "Создает новый промокод с заданными параметрами")
    @ApiResponse(responseCode = "201", description = "Промокод успешно создан")
    @PostMapping
    public PromoCodeDto createPromoCode(@RequestBody PromoCodeDto promoCodeDto, @AuthenticationPrincipal User currentUser) {
        authorizationService.authorizeAdmin(currentUser.getNickname());
        return promoCodeService.createPromoCode(promoCodeDto);
    }

    @Operation(summary = "Получить промокод по коду", description = "Возвращает информацию о промокоде по его коду")
    @ApiResponse(responseCode = "200", description = "Промокод успешно найден")
    @GetMapping
    public PromoCodeDto getPromoCodeByCode(@RequestParam String code, @AuthenticationPrincipal User currentUser) {
        authorizationService.authorizeAdmin(currentUser.getNickname());
        return promoCodeService.getPromoCodeByCode(code);
    }

    @Operation(summary = "Получить все активные промокоды", description = "Возвращает список всех активных промокодов")
    @ApiResponse(responseCode = "200", description = "Список активных промокодов успешно получен")
    @GetMapping("/active")
    public List<PromoCodeDto> getAllActivePromoCodes(@AuthenticationPrincipal User currentUser) {
        authorizationService.authorizeAdmin(currentUser.getNickname());
        return promoCodeService.getAllActivePromoCodes();
    }

    @Operation(summary = "Получить все промокоды", description = "Возвращает список всех промокодов")
    @ApiResponse(responseCode = "200", description = "Список промокодов успешно получен")
    @GetMapping("/")
    public List<PromoCodeDto> getAllPromoCodes(@AuthenticationPrincipal User currentUser) {
        authorizationService.authorizeAdmin(currentUser.getNickname());
        return promoCodeService.getAllPromoCodes();
    }

}
