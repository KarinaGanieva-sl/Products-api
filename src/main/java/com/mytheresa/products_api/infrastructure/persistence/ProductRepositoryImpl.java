package com.mytheresa.products_api.infrastructure.persistence;

import com.mytheresa.products_api.domain.model.Product;
import com.mytheresa.products_api.domain.repository.ProductRepository;
import com.mytheresa.products_api.infrastructure.persistence.jpa.ProductJPARepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ProductRepositoryImpl implements ProductRepository {
    
    private final ProductJPARepository jpaRepository;
    private final ProductEntityMapper mapper;

    @Override
    public List<Product> findAll(Sort sort) {
        return jpaRepository.findAll(sort).stream()
            .map(mapper::toDomain)
            .toList();
    }

    @Override
    public List<Product> findByCategory(String category, Sort sort) {
        return jpaRepository.findByCategory(category, sort).stream()
            .map(mapper::toDomain)
            .toList();
    }
}