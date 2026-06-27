package com.productservice.products.models;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Product {
    Long id;
    String title;
    String desc;
    Double price;
    String image;
    Category category;
}
