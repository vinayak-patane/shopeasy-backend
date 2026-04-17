package com.vinayak.ecommerce.controller;

import com.vinayak.ecommerce.dto.request.OrderRequest;
import com.vinayak.ecommerce.dto.response.ApiResponse;
import com.vinayak.ecommerce.dto.response.OrderResponse;
import com.vinayak.ecommerce.entity.Order;
import com.vinayak.ecommerce.service.impl.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Tag(name = "Orders", description = "Order placement and tracking")
@SecurityRequirement(name = "bearerAuth")
public class OrderController {

    private final OrderService orderService;

    /**
     * POST /api/orders/place
     * Place a new order from the current user's cart.
     */
    @PostMapping("/place")
    @Operation(summary = "Place order from cart")
    public ResponseEntity<ApiResponse<OrderResponse>> placeOrder(
            @Valid @RequestBody OrderRequest.Place request,
            @AuthenticationPrincipal UserDetails user) {
        OrderResponse order = orderService.placeOrder(user.getUsername(), request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Order placed successfully", order));
    }

    /**
     * GET /api/orders/my
     * Get all orders belonging to the logged-in user.
     */
    @GetMapping("/my")
    @Operation(summary = "Get my orders")
    public ResponseEntity<ApiResponse<List<OrderResponse>>> getMyOrders(
            @AuthenticationPrincipal UserDetails user) {
        return ResponseEntity.ok(
                ApiResponse.success(orderService.getMyOrders(user.getUsername())));
    }

    /**
     * GET /api/orders/{id}
     * Get a specific order by ID. Users can only see their own; admins see all.
     */
    @GetMapping("/{id}")
    @Operation(summary = "Get order by ID")
    public ResponseEntity<ApiResponse<OrderResponse>> getById(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails user) {
        return ResponseEntity.ok(
                ApiResponse.success(orderService.getOrderById(id, user.getUsername())));
    }

    /**
     * PATCH /api/orders/{id}/status
     * Admin only — update order status (CONFIRMED, SHIPPED, DELIVERED, CANCELLED).
     */
    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update order status (admin only)")
    public ResponseEntity<ApiResponse<OrderResponse>> updateStatus(
            @PathVariable Long id,
            @RequestParam Order.Status status) {
        return ResponseEntity.ok(
                ApiResponse.success("Order status updated", orderService.updateStatus(id, status)));
    }

    /**
     * GET /api/orders  (admin only)
     * Get all orders across all users with pagination.
     */
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get all orders (admin only)")
    public ResponseEntity<ApiResponse<List<OrderResponse>>> getAllOrders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(
                ApiResponse.success(orderService.getAllOrders(page, size)));
    }
}
