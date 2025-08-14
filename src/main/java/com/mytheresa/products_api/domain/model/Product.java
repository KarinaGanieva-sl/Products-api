package com.mytheresa.products_api.domain.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

@Getter
public class Product {
    private final String sku;
    private final double price;
    private final String description;
    private final String category;

    @JsonCreator
    public Product(
            @JsonProperty("sku") String sku,
            @JsonProperty("price") double price,
            @JsonProperty("description") String description,
            @JsonProperty("category") String category
    ) {
        this.sku = sku;
        this.price = price;
        this.description = description;
        this.category = category;
    }

    public boolean isSpecialSku() {
        return sku.endsWith("5");
    }
}