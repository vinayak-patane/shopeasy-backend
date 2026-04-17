package com.vinayak.ecommerce.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;

public class ProductRequest {

    @Data
    public static class Create {
        @NotBlank(message = "Product name is required")
        private String name;

        private String description;

        @NotNull(message = "Price is required")
        @DecimalMin(value = "0.0", inclusive = false, message = "Price must be positive")
        private BigDecimal price;

        @Min(value = 0, message = "Stock cannot be negative")
        private Integer stockQuantity = 0;

        private String imageUrl;

        private Long categoryId;
    }

    @Data
    public static class Update {
        private String name;
        private String description;
        private BigDecimal price;
        private Integer stockQuantity;
        private String imageUrl;
        private Long categoryId;
        private Boolean active;
    }
}
