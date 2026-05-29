package com.example.demo.service;

import com.example.demo.dto.request.ProductCreateRequest;
import com.example.demo.dto.request.ProductPatchRequest;
import com.example.demo.dto.request.ProductUpdateRequest;
import com.example.demo.enity.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();

    Product getProductById(Long id);

    Product createProduct(ProductCreateRequest request);

    Product updateFull(Long id, ProductUpdateRequest request);

    Product updatePartial(Long id, ProductPatchRequest request);

    void delete(Long id);
}
