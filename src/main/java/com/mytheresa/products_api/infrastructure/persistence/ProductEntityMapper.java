package com.mytheresa.products_api.infrastructure.persistence;

import com.mytheresa.products_api.domain.model.Product;
import com.mytheresa.products_api.infrastructure.persistence.entity.ProductEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductEntityMapper {
    Product toDomain(ProductEntity entity);
    ProductEntity toEntity(Product domain);
}