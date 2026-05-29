package com.example.demo.mapper;

import com.example.demo.dto.request.ProductCreateRequest;
import com.example.demo.enity.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    Product toProduct(ProductCreateRequest productRequest);
    
}
