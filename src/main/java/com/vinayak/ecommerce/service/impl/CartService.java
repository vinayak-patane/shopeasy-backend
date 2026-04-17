package com.vinayak.ecommerce.service.impl;

import com.vinayak.ecommerce.dto.request.CartRequest;
import com.vinayak.ecommerce.dto.response.CartResponse;
import com.vinayak.ecommerce.entity.CartItem;
import com.vinayak.ecommerce.entity.Product;
import com.vinayak.ecommerce.entity.User;
import com.vinayak.ecommerce.exception.BadRequestException;
import com.vinayak.ecommerce.exception.ResourceNotFoundException;
import com.vinayak.ecommerce.repository.CartItemRepository;
import com.vinayak.ecommerce.repository.ProductRepository;
import com.vinayak.ecommerce.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public CartResponse getCart(String email) {
        User user = findUser(email);
        List<CartItem> items = cartItemRepository.findByUserId(user.getId());
        return buildCartResponse(items);
    }

    @Transactional
    public CartResponse addItem(String email, CartRequest.AddItem request) {
        User user = findUser(email);
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product", request.getProductId()));

        if (product.getStockQuantity() < request.getQuantity()) {
            throw new BadRequestException("Insufficient stock. Available: " + product.getStockQuantity());
        }

        cartItemRepository.findByUserIdAndProductId(user.getId(), product.getId())
                .ifPresentOrElse(
                        existing -> existing.setQuantity(existing.getQuantity() + request.getQuantity()),
                        () -> cartItemRepository.save(CartItem.builder()
                                .user(user).product(product).quantity(request.getQuantity()).build())
                );

        return buildCartResponse(cartItemRepository.findByUserId(user.getId()));
    }

    @Transactional
    public CartResponse updateItem(String email, CartRequest.UpdateItem request) {
        User user = findUser(email);
        CartItem item = cartItemRepository
                .findByUserIdAndProductId(user.getId(), request.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found"));

        item.setQuantity(request.getQuantity());
        cartItemRepository.save(item);
        return buildCartResponse(cartItemRepository.findByUserId(user.getId()));
    }

    @Transactional
    public CartResponse removeItem(String email, Long productId) {
        User user = findUser(email);
        cartItemRepository.deleteByUserIdAndProductId(user.getId(), productId);
        return buildCartResponse(cartItemRepository.findByUserId(user.getId()));
    }

    @Transactional
    public void clearCart(String email) {
        User user = findUser(email);
        cartItemRepository.deleteByUserId(user.getId());
    }

    private CartResponse buildCartResponse(List<CartItem> items) {
        List<CartResponse.CartItemResponse> responseItems = items.stream()
                .map(CartResponse.CartItemResponse::from)
                .collect(Collectors.toList());

        BigDecimal total = responseItems.stream()
                .map(CartResponse.CartItemResponse::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return CartResponse.builder()
                .items(responseItems)
                .totalAmount(total)
                .totalItems(responseItems.size())
                .build();
    }

    private User findUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
}
