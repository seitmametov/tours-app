package com.devbaktiyarov.tours_app.service.security;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Service
public class OtpCacheServiceImpl implements OtpCacheService {

    private static final String OTP_CACHE = "otpCache";

    private final ConcurrentMap<String, String> otpStorage = new ConcurrentHashMap<>();

    @CachePut(value = OTP_CACHE, key = "#phoneNumber")
    public String saveOtp(String phoneNumber, String otp) {
        otpStorage.put(phoneNumber, otp);
        return otp;
    }

    @Cacheable(value = OTP_CACHE, key = "#phoneNumber")
    public String getOtp(String phoneNumber) {
        return otpStorage.get(phoneNumber);
    }

    @CacheEvict(value = OTP_CACHE, key = "#phoneNumber")
    public void evictOtp(String phoneNumber) {
        otpStorage.remove(phoneNumber);
    }

    public boolean validateOtp(String phoneNumber, String otp) {
        String cachedOtp = getOtp(phoneNumber);
        if (cachedOtp != null && cachedOtp.equals(otp)) {
            evictOtp(phoneNumber);
            return true;
        }
        return false;
    }
}
