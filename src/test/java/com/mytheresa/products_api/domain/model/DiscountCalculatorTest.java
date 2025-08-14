package com.mytheresa.products_api.domain.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DiscountCalculatorTest {

    @Test
    void shouldApply30PercentForSpecialSku() {
        Product product = new Product("SKU0005", 100.0, "Test", "Any");
        DiscountCalculator.DiscountResult result = DiscountCalculator.calculateDiscount(product);
        assertEquals(30, result.percentage());
        assertEquals("SKU_SPECIAL", result.type());
    }

    @Test
    void shouldApply15PercentForElectronics() {
        Product product = new Product("SKU0001", 100.0, "Test", "Electronics");
        DiscountCalculator.DiscountResult result = DiscountCalculator.calculateDiscount(product);
        assertEquals(15, result.percentage());
        assertEquals("ELECTRONICS_CATEGORY", result.type());
    }

    @Test
    void shouldApply25PercentForHomeKitchen() {
        Product product = new Product("SKU0010", 100.0, "Test", "Home & Kitchen");
        DiscountCalculator.DiscountResult result = DiscountCalculator.calculateDiscount(product);
        assertEquals(25, result.percentage());
        assertEquals("HOME_KITCHEN_CATEGORY", result.type());
    }

    @Test
    void shouldPrioritizeSkuOverCategory() {
        Product product = new Product("SKU0025", 100.0, "Test", "Electronics");
        DiscountCalculator.DiscountResult result = DiscountCalculator.calculateDiscount(product);
        assertEquals(30, result.percentage());
    }

    @Test
    void shouldReturnNoDiscountForOtherCategories() {
        Product product = new Product("SKU0004", 100.0, "Test", "Clothing");
        DiscountCalculator.DiscountResult result = DiscountCalculator.calculateDiscount(product);
        assertEquals(0, result.percentage());
        assertEquals("NONE", result.type());
    }
}