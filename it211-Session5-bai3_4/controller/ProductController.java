package com.example.demo.controller;

import com.example.demo.dto.request.ProductCreateRequest;
import com.example.demo.dto.request.ProductPatchRequest;
import com.example.demo.dto.request.ProductUpdateRequest;
import com.example.demo.dto.response.ApiResponse;
import com.example.demo.enity.Product;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.service.impl.ProductServiceImp;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/products")
public class ProductController {
    private final ProductServiceImp productService;

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ApiResponse<Product> getProductById(@PathVariable Long id) {
        return ApiResponse.<Product>builder()
                .data(productService.getProductById(id))
                .build();
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Product>> createProduct(@RequestBody @Valid ProductCreateRequest request) {
        return ResponseEntity.ok()
                .body(ApiResponse.<Product>builder()
                        .data(productService.createProduct(request))
                        .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> updateProduct(
            @PathVariable Long id,
            @RequestBody @Valid ProductUpdateRequest request
    ) {
        return ResponseEntity.ok()
                .body(ApiResponse.<Product>builder()
                        .data(productService.updateFull(id, request))
                        .build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> patchProduct(
            @PathVariable Long id,
            @RequestBody @Valid ProductPatchRequest request
    ) {
        return ResponseEntity.ok()
                .body(ApiResponse.<Product>builder()
                        .data(productService.updatePartial(id, request))
                        .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
