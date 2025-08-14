package com.mytheresa.products_api.domain.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ProductTest {

    @Test
    void shouldIdentifySpecialSku() {
        Product product = new Product("SKU1235", 100.0, "Test", "Any");
        assertTrue(product.isSpecialSku(), "SKU ending with '5' should be special");
    }

    @Test
    void shouldNotMarkNormalSkuAsSpecial() {
        Product product = new Product("SKU1234", 100.0, "Test", "Any");
        assertFalse(product.isSpecialSku(), "SKU not ending with '5' should not be special");
    }

    @Test
    void shouldHandleEmptySku() {
        Product product = new Product("", 100.0, "Test", "Any");
        assertFalse(product.isSpecialSku(), "Empty SKU should not be special");
    }

    @Test
    void shouldHandleShortSku() {
        Product product = new Product("5", 100.0, "Test", "Any");
        assertTrue(product.isSpecialSku(), "Single character '5' should be special");
    }
}