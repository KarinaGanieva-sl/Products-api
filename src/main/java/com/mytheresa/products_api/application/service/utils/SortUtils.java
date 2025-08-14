package com.mytheresa.products_api.application.service.utils;

import org.springframework.data.domain.Sort;

public class SortUtils {
    public static Sort.Direction parseDirection(String direction, Sort.Direction defaultDirection) {
        if (direction == null) return defaultDirection;
        try {
            return Sort.Direction.valueOf(direction.toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new InvalidSortDirectionException(direction);
        }
    }
}