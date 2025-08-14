package com.mytheresa.products_api.domain.model;

public class DiscountCalculator {
    public static DiscountResult calculateDiscount(Product product) {
        if (product.isSpecialSku()) {
            return new DiscountResult(30, "SKU_SPECIAL");
        }

        if ("Electronics".equals(product.getCategory())) {
            return new DiscountResult(15, "ELECTRONICS_CATEGORY");
        }

        if ("Home & Kitchen".equals(product.getCategory())) {
            return new DiscountResult(25, "HOME_KITCHEN_CATEGORY");
        }

        return DiscountResult.NO_DISCOUNT;
    }

    public record DiscountResult(int percentage, String type) {
        public static final DiscountResult NO_DISCOUNT = new DiscountResult(0, "NONE");
    }
}