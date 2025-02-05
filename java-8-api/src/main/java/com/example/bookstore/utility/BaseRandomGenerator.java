package com.example.bookstore.utility;

import java.security.SecureRandom;
import java.util.Random;

/**
 * Base abstract class for random string generators.
 */
public abstract class BaseRandomGenerator {
    protected static final Random secureRandom = new SecureRandom();

    /**
     * Generates a random string of specified length.
     *
     * @param length the length of the random string to generate
     * @return a random string
     * @throws IllegalArgumentException if length is negative
     */
    public abstract String generateRandomString(int length);

    /**
     * Generates a random string with a default length.
     *
     * @return a random string
     */
    public String generateRandomString() {
        return generateRandomString(10);
    }

    /**
     * Generates a unique identifier.
     *
     * @return a unique identifier string
     */
    public String generateUniqueId() {
        return generateRandomString(16);
    }

    /**
     * Validates the length input.
     *
     * @param length the length to validate
     * @throws IllegalArgumentException if length is negative
     */
    protected void validateLength(int length) {
        if (length < 0) {
            throw new IllegalArgumentException("Length must be non-negative");
        }
    }
}