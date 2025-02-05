package com.example.bookstore.utility;

import org.springframework.stereotype.Component;

/**
 * Generator for alphanumeric random strings.
 */
@Component
public class AlphanumericRandomGenerator extends BaseRandomGenerator {
    private static final String ALPHA_NUMERIC_STRING = 
        "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    @Override
    public String generateRandomString(int length) {
        validateLength(length);

        StringBuilder builder = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int randomIndex = secureRandom.nextInt(ALPHA_NUMERIC_STRING.length());
            builder.append(ALPHA_NUMERIC_STRING.charAt(randomIndex));
        }
        return builder.toString();
    }
}