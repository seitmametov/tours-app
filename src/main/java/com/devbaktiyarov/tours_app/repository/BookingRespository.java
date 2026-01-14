package com.devbaktiyarov.tours_app.repository;

import com.devbaktiyarov.tours_app.entity.Booking;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRespository extends JpaRepository<Booking, Long> {
    List<Booking> findByUserNickname(String nickname);
}
