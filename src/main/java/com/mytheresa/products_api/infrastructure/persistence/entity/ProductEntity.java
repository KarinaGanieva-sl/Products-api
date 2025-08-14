package com.mytheresa.products_api.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductEntity {
    @Id
//    @Column(nullable = false)
    private String sku;
    
    @Column(nullable = false)
    private double price;
    
    @Column(length = 500)
    private String description;
    
    @Column(nullable = false, length = 50)
    private String category;
}