package com.example.btvn.models.dto.req;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record ProductReq(

        @NotBlank(message = "Name must be not empty")
        String name,

        @NotBlank(message = "SKU must be not empty")
        String sku,

        @NotNull(message = "Import price must be not null")
        @DecimalMin(value = "0.0", inclusive = true, message = "Import price must be >= 0")
        BigDecimal importPrice,

        @NotNull(message = "Sell price must be not null")
        @DecimalMin(value = "0.0", inclusive = true, message = "Sell price must be >= 0")
        BigDecimal sellPrice,

        @NotNull(message = "Stock must be not null")
        Integer stockQuantity

) {
}
