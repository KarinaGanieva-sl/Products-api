package com.mytheresa.products_api.infrastructure.config;

import com.mytheresa.products_api.infrastructure.persistence.jpa.ProductJPARepository;
import com.mytheresa.products_api.infrastructure.persistence.entity.ProductEntity;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {
    
    private final ProductJPARepository repository;

    @PostConstruct
    public void init() {
        if (repository.count() == 0) {
            repository.saveAll(List.of(
                new ProductEntity("SKU0001", 19.99, "Wireless Mouse", "Electronics"),
                new ProductEntity("SKU0002", 499.00, "4K Smart TV", "Electronics"),
                new ProductEntity("SKU0030", 7.50, "Pack of Pens", "Stationery")
            ));
        }
    }
}