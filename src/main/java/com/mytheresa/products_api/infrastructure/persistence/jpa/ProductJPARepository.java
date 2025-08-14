package com.mytheresa.products_api.infrastructure.persistence.jpa;

import com.mytheresa.products_api.infrastructure.persistence.entity.ProductEntity;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductJPARepository extends JpaRepository<ProductEntity, String> {

    List<ProductEntity> findByCategory(@Param("category") String category, Sort sort);

    List<ProductEntity> findAll(Sort sort);
}