package com.devbaktiyarov.tours_app.service.security;

public interface OtpCacheService {

    String saveOtp(String phoneNumber, String otp);

    String getOtp(String phoneNumber);

    void evictOtp(String phoneNumber);

    boolean validateOtp(String phoneNumber, String otp);

}