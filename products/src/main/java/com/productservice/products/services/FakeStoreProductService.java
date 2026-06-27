package com.productservice.products.services;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.productservice.products.dtos.FakeStoreProductDto;
import com.productservice.products.models.Category;
import com.productservice.products.models.Product;

@Service
public class FakeStoreProductService implements ProductService {

    RestTemplate restTemplate;

    public FakeStoreProductService(RestTemplate restTemplate){
        this.restTemplate=restTemplate;
    }

    @Override
    public Product getProductById(Long id) {
        FakeStoreProductDto fakeStoreProductDto = restTemplate.getForObject("https://fakestoreapi.com/products/"+id, FakeStoreProductDto.class);
        return convertFakeStoreProductDtoToProduct(fakeStoreProductDto);
    }

    private Product convertFakeStoreProductDtoToProduct(FakeStoreProductDto fakeStoreProductDto){
        if (fakeStoreProductDto == null) {
        return null;
    }

    Product product = new Product();
    product.setId(fakeStoreProductDto.getId());
    product.setTitle(fakeStoreProductDto.getTitle());
    product.setPrice(fakeStoreProductDto.getPrice());
    
    // Mapping description to desc (notice the field name mismatch)
    product.setDesc(fakeStoreProductDto.getDescription());
    
    // Setting up the nested Category object
    Category category = new Category();
    category.setTitle(fakeStoreProductDto.getCategory());
    // Note: FakeStore DTO doesn't provide a category ID, so it remains null/unset here
    
    product.setCategory(category);
    
    // Note: FakeStoreProductDto does not contain an 'image' field in your definition,
    // so product.setImage() is omitted. If FakeStore adds it later, map it here.

    return product;
    }
    
}
