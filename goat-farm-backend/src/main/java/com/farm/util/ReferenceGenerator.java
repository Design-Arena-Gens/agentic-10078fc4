package com.farm.util;

import java.security.SecureRandom;

public final class ReferenceGenerator {

    private static final SecureRandom RANDOM = new SecureRandom();

    private ReferenceGenerator() {
    }

    public static String generate(String prefix) {
        long randomPart = Math.abs(RANDOM.nextLong());
        return prefix + "-" + Long.toString(randomPart, 36).toUpperCase();
    }
}
