package com.mytheresa.products_api.application.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.mytheresa.products_api.domain.model.Product;
import com.mytheresa.products_api.domain.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Sort;

import java.util.List;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService productService;

    @Test
    void shouldApplyDiscountsInProductResponse() {
        Product electronicsProduct = new Product("SKU0002", 500.0, "TV", "Electronics");
        Product specialProduct = new Product("SKU0005", 120.0, "Headphones", "Electronics");

        when(repository.findAll(Sort.unsorted())).thenReturn(List.of(electronicsProduct, specialProduct));

        var results = productService.getProducts(null, null, null);
        assertEquals(2, results.size());

        var tvResponse = results.get(0);
        assertEquals(500.0, tvResponse.getOriginalPrice());
        assertEquals(425.0, tvResponse.getFinalPrice()); // 15% скидка
        assertEquals("ELECTRONICS_CATEGORY", tvResponse.getDiscountType());

        var headphonesResponse = results.get(1);
        assertEquals(120.0, headphonesResponse.getOriginalPrice());
        assertEquals(84.0, headphonesResponse.getFinalPrice()); // 30% скидка
        assertEquals("SKU_SPECIAL", headphonesResponse.getDiscountType());
    }

    @Test
    void shouldHandleZeroDiscountCorrectly() {
        Product clothingProduct = new Product("SKU0004", 50.0, "T-Shirt", "Clothing");
        when(repository.findByCategory("Clothing", Sort.unsorted())).thenReturn(List.of(clothingProduct));

        var results = productService.getProducts("Clothing", null, null);

        assertEquals(1, results.size());
        assertEquals(50.0, results.get(0).getFinalPrice());
        assertEquals("NONE", results.get(0).getDiscountType());
    }

    @Test
    void shouldApplyHomeAndKitchenDiscount() {
        Product homeProduct = new Product("SKU0030", 100.0, "Blender", "Home & Kitchen");
        when(repository.findByCategory("Home & Kitchen", Sort.unsorted())).thenReturn(List.of(homeProduct));

        var results = productService.getProducts("Home & Kitchen", null, null);

        assertEquals(1, results.size());
        assertEquals(100.0, results.get(0).getOriginalPrice());
        assertEquals(75.0, results.get(0).getFinalPrice());
        assertEquals("HOME_KITCHEN_CATEGORY", results.get(0).getDiscountType());
    }

    @Test
    void shouldPrioritizeSpecialSkuDiscountOverCategoryDiscount() {
        Product specialHomeProduct = new Product("SKU0015", 200.0, "Security Camera", "Home & Kitchen");
        when(repository.findByCategory("Home & Kitchen", Sort.unsorted())).thenReturn(List.of(specialHomeProduct));

        var results = productService.getProducts("Home & Kitchen", null, null);

        assertEquals(1, results.size());
        assertEquals(200.0, results.get(0).getOriginalPrice());
        assertEquals(140.0, results.get(0).getFinalPrice());
        assertEquals("SKU_SPECIAL", results.get(0).getDiscountType());
    }

    @Test
    void shouldFilterByCategory() {
        Product prod1 = new Product("SKU0001", 10.0, "Mouse", "Electronics");
        Product prod2 = new Product("SKU0003", 20.0, "Mug", "Home & Kitchen");

        when(repository.findByCategory("Electronics", Sort.unsorted())).thenReturn(List.of(prod1));

        var results = productService.getProducts("Electronics", null, null);

        assertEquals(1, results.size());
        assertEquals("Electronics", results.get(0).getCategory());
    }

    @Test
    void shouldSortByPriceDescending() {
        Product product1 = new Product("SKU0001", 100.0, "A", "Electronics");
        Product product2 = new Product("SKU0002", 200.0, "B", "Electronics");

        when(repository.findAll(any())).thenReturn(List.of(product2, product1));

        var results = productService.getProducts(null, "price", "desc");

        assertEquals(200.0, results.get(0).getOriginalPrice());
        assertEquals(100.0, results.get(1).getOriginalPrice());
    }

    @Test
    void shouldReturnEmptyListForUnknownCategory() {
        when(repository.findByCategory("Unknown", Sort.unsorted())).thenReturn(List.of());
        var results = productService.getProducts("Unknown", null, null);
        assertTrue(results.isEmpty());
    }
}