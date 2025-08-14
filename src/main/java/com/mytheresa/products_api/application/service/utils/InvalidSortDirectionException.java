package com.mytheresa.products_api.application.service.utils;

public class InvalidSortDirectionException extends RuntimeException {
    public InvalidSortDirectionException(String direction) {
        super("Invalid sort direction: " + direction);
    }
}