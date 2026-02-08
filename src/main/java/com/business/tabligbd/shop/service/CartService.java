package com.business.tabligbd.shop.service;

import com.business.tabligbd.common.exceptions.BadRequestException;
import com.business.tabligbd.common.exceptions.NotFoundException;
import com.business.tabligbd.shop.domain.dto.request.AddToCartRequest;
import com.business.tabligbd.shop.domain.dto.request.UpdateCartRequest;
import com.business.tabligbd.shop.domain.dto.response.CartResponse;
import com.business.tabligbd.shop.domain.entity.CartItem;
import com.business.tabligbd.shop.domain.entity.Product;
import com.business.tabligbd.shop.mapper.CartMapper;
import com.business.tabligbd.shop.repository.CartItemRepository;
import com.business.tabligbd.shop.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class CartService {

    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;

    public CartService(CartItemRepository cartItemRepository, ProductRepository productRepository) {
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
    }

    @Transactional(readOnly = true)
    public CartResponse getCart(String userId) {
        List<CartItem> items = cartItemRepository.findByUserIdOrderByCreatedAtDesc(userId);
        return CartMapper.toCartResponse(userId, items);
    }

    @Transactional
    public CartResponse addToCart(AddToCartRequest request) {
        Product product = productRepository.findById(request.productId())
                .orElseThrow(() -> new NotFoundException("Product not found: " + request.productId()));

        if (!product.getIsAvailable()) {
            throw new BadRequestException("Product is not available: " + product.getName());
        }

        if (product.getStockQuantity() < request.quantity()) {
            throw new BadRequestException("Insufficient stock. Available: " + product.getStockQuantity());
        }

        // Check if product already in cart for this user
        Optional<CartItem> existing = cartItemRepository.findByUserIdAndProductId(
                request.userId(), request.productId());

        if (existing.isPresent()) {
            CartItem cartItem = existing.get();
            int newQty = cartItem.getQuantity() + request.quantity();
            if (product.getStockQuantity() < newQty) {
                throw new BadRequestException("Insufficient stock. Available: " + product.getStockQuantity()
                        + ", Already in cart: " + cartItem.getQuantity());
            }
            cartItem.setQuantity(newQty);
            cartItemRepository.save(cartItem);
        } else {
            CartItem cartItem = new CartItem();
            cartItem.setUserId(request.userId());
            cartItem.setProduct(product);
            cartItem.setQuantity(request.quantity());
            cartItemRepository.save(cartItem);
        }

        return getCart(request.userId());
    }

    @Transactional
    public CartResponse updateCartItem(Long cartItemId, UpdateCartRequest request) {
        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new NotFoundException("Cart item not found: " + cartItemId));

        Product product = cartItem.getProduct();
        if (product.getStockQuantity() < request.quantity()) {
            throw new BadRequestException("Insufficient stock. Available: " + product.getStockQuantity());
        }

        cartItem.setQuantity(request.quantity());
        cartItemRepository.save(cartItem);

        return getCart(cartItem.getUserId());
    }

    @Transactional
    public CartResponse removeCartItem(Long cartItemId) {
        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new NotFoundException("Cart item not found: " + cartItemId));

        String userId = cartItem.getUserId();
        cartItemRepository.delete(cartItem);

        return getCart(userId);
    }

    @Transactional
    public void clearCart(String userId) {
        cartItemRepository.deleteByUserId(userId);
    }
}
