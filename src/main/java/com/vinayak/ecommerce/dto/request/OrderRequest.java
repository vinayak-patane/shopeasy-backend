package com.vinayak.ecommerce.dto.request;

import com.vinayak.ecommerce.entity.Order;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

public class OrderRequest {

    @Data
    public static class Place {
        @NotBlank(message = "Shipping address is required")
        private String shippingAddress;
    }

    @Data
    public static class UpdateStatus {
        private Order.Status status;
    }
}
