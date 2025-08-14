package com.mytheresa.products_api.application.service;

import com.mytheresa.products_api.application.dto.ProductResponse;
import com.mytheresa.products_api.application.service.utils.SortUtils;
import com.mytheresa.products_api.domain.model.DiscountCalculator;
import com.mytheresa.products_api.domain.model.Product;
import com.mytheresa.products_api.domain.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository repository;

    public List<ProductResponse> getProducts(
            String category,
            String sortField,
            String direction) {
        Sort sort;
        if (sortField != null && direction != null) {
            sort = Sort.by(SortUtils.parseDirection(direction, Sort.Direction.ASC), sortField.toLowerCase());
        } else {
            sort = Sort.unsorted();
        }
        List<Product> products;
        if (category != null) {
            products = repository.findByCategory(category, sort);
        } else {
            products = repository.findAll(sort);
        }
        return products.stream()
                .map(this::toResponse)
                .toList();
    }
    
    private ProductResponse toResponse(Product product) {
        var discount = DiscountCalculator.calculateDiscount(product);
        double finalPrice = product.getPrice() * (100 - discount.percentage()) / 100;
        
        return new ProductResponse(
            product.getSku(),
            product.getPrice(),
            finalPrice,
            product.getDescription(),
            product.getCategory(),
            discount.type(),
            discount.percentage()
        );
    }
}