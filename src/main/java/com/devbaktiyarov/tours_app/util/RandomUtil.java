package com.devbaktiyarov.tours_app.util;

import java.security.SecureRandom;

public class RandomUtil {

    private static final String LETTERS = "abcdefghijklmnopqrstuvwxyz";
    private static final String LETTERS_AND_DIGITS = "abcdefghijklmnopqrstuvwxyz0123456789";
    private static final SecureRandom random = new SecureRandom();

    public static String generateRandomUsername() {
        StringBuilder sb = new StringBuilder("user_");
        for (int i = 0; i < 6; i++) {
            int idx = random.nextInt(LETTERS.length());
            sb.append(LETTERS.charAt(idx));
        }
        return sb.toString();
    }

    public static String generateRandomPassword() {
        String chars = LETTERS_AND_DIGITS;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 8; i++) {
            int idx = random.nextInt(chars.length());
            sb.append(chars.charAt(idx));
        }
        return sb.toString();
    }
}