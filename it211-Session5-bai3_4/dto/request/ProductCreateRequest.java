package com.example.demo.dto.request;

import com.example.demo.exception.ErrorCode;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductCreateRequest {
    @NotBlank(message = "ENTITY_FIELD_REASON")
    private String name;

    @NotNull(message = "PRODUCT_PRICE_REQUIRED")
    @Min(value = 0, message = "PRODUCT_PRICE_INVALID")
    private Double price;
}
