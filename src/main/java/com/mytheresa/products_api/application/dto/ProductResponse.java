package com.mytheresa.products_api.application.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ProductResponse {
    private final String sku;
    private final double originalPrice;
    private final double finalPrice;
    private final String description;
    private final String category;
    private final String discountType;
    private final int discountPercentage;
}