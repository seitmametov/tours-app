package com.devbaktiyarov.tours_app.service;

import com.devbaktiyarov.tours_app.entity.User;

public interface EmailService {
    void sendVerificationEmail(User user, String siteURL);
    void sendResetPasswordEmail(String email, String token, String siteURL);
}
