package com.productservice.products.services;

import com.productservice.products.models.Product;

/**
 * ProductService
 */
public interface ProductService {

    Product getProductById(Long id);
    
}