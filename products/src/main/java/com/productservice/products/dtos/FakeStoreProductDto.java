package com.productservice.products.dtos;

import lombok.Getter;
import lombok.Setter;

/**
 * FakeStoreProductDto
 */
@Getter
@Setter
public class FakeStoreProductDto {

    Long id;
    String title;
    Double price;
    String category;
    String description;
    
}