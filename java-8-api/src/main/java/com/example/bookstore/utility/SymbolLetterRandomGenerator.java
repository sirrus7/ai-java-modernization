package com.example.bookstore.utility;

import org.springframework.stereotype.Component;

/**
 * Generator for random strings including symbols and letters.
 */
@Component
public class SymbolLetterRandomGenerator extends BaseRandomGenerator {
    private static final String SYMBOL_LETTER_STRING = 
        "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz" +
        "0123456789!@#$%^&*()_+-=[]{}|;:,.<>?";

    @Override
    public String generateRandomString(int length) {
        validateLength(length);

        StringBuilder builder = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int randomIndex = secureRandom.nextInt(SYMBOL_LETTER_STRING.length());
            builder.append(SYMBOL_LETTER_STRING.charAt(randomIndex));
        }
        return builder.toString();
    }
}