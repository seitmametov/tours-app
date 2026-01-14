package com.devbaktiyarov.tours_app.repository;

import com.devbaktiyarov.tours_app.entity.PromoCode;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PromoCodeRepository extends JpaRepository<PromoCode, Long> {
    Optional<PromoCode> findByCode(String code);
    List<PromoCode> findAll();
}
