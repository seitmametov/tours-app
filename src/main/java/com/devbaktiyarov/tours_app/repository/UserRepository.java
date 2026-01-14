package com.devbaktiyarov.tours_app.repository;

import com.devbaktiyarov.tours_app.entity.User;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    Optional<User> findByVerificationCode(String verificationCode);

    boolean existsByNickname(String nickname);
    
    Optional<User> findByNickname(String nickname);

    Optional<User> findByPhoneNumber(String phoneNumber);
}
