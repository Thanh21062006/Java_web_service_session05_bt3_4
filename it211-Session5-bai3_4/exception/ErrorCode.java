package com.example.demo.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
@AllArgsConstructor
public enum ErrorCode {
    // để tạm mess tiếng việt, có thể để thêm trường http
    PRODUCT_EXIST(1001, "Sản phẩm đã tồn tại"),
    ENTITY_FIELD_REASON(1002, "Không để tên sản phẩm trống"),
    PRODUCT_PRICE_REQUIRED(1003, "Không để giá của sản phầm trống"),
    PRODUCT_PRICE_INVALID(1004, "Giá của sản phẩm phải lớn hơn hoặc bằng 0"),
    PRODUCT_NOT_FOUND(1005, "Không tìm thấy sản phẩm"),


    INVALID_REQUEST(999, "Dữ liệu Json trống");


    private int code;
    private String message;
}
