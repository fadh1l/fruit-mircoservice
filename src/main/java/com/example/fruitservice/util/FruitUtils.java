package com.example.fruitservice.util;

import org.springframework.util.StringUtils;

public final class FruitUtils {

    private FruitUtils() {
        // prevent instantiation
    }

    public static boolean isFruitNameValid(String name) {
        return StringUtils.hasText(name);
    }
}
