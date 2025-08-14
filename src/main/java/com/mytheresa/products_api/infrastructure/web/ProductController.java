package com.mytheresa.products_api.infrastructure.web;

import com.mytheresa.products_api.application.dto.ProductResponse;
import com.mytheresa.products_api.application.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping
    public List<ProductResponse> getProducts(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String sortField,
            @RequestParam(required = false) String direction) {

        return productService.getProducts(
                category,
                sortField,
                direction
        );
    }
}