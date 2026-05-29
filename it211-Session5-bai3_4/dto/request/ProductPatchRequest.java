package com.example.demo.dto.request;

import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ProductPatchRequest {
    private String name;

    @Min(value = 0, message = "PRODUCT_PRICE_INVALID")
    private Double price;
}
