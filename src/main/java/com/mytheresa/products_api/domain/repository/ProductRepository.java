package com.mytheresa.products_api.domain.repository;

import com.mytheresa.products_api.domain.model.Product;
import org.springframework.data.domain.Sort;

import java.util.List;

public interface ProductRepository {
    List<Product> findAll(Sort sort);
    List<Product> findByCategory(String category, Sort sort);
}