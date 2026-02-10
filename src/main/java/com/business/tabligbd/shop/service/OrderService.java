package com.business.tabligbd.shop.service;

import com.business.tabligbd.common.exceptions.BadRequestException;
import com.business.tabligbd.common.exceptions.NotFoundException;
import com.business.tabligbd.shop.domain.dto.request.CheckoutRequest;
import com.business.tabligbd.shop.domain.dto.response.OrderResponse;
import com.business.tabligbd.shop.domain.entity.CartItem;
import com.business.tabligbd.shop.domain.entity.Order;
import com.business.tabligbd.shop.domain.entity.OrderItem;
import com.business.tabligbd.shop.domain.entity.Product;
import com.business.tabligbd.shop.domain.enums.OrderStatus;
import com.business.tabligbd.shop.mapper.OrderMapper;
import com.business.tabligbd.shop.repository.CartItemRepository;
import com.business.tabligbd.shop.repository.OrderRepository;
import com.business.tabligbd.shop.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository,
                        CartItemRepository cartItemRepository,
                        ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public OrderResponse checkout(CheckoutRequest request) {
        List<CartItem> cartItems = cartItemRepository.findByUserIdOrderByCreatedAtDesc(request.userId());

        if (cartItems.isEmpty()) {
            throw new BadRequestException("Cart is empty. Add products before checkout.");
        }

        // Validate stock for all items
        for (CartItem cartItem : cartItems) {
            Product product = cartItem.getProduct();
            if (!product.getIsAvailable()) {
                throw new BadRequestException("Product is no longer available: " + product.getName());
            }
            if (product.getStockQuantity() < cartItem.getQuantity()) {
                throw new BadRequestException("Insufficient stock for \"" + product.getName()
                        + "\". Available: " + product.getStockQuantity()
                        + ", Requested: " + cartItem.getQuantity());
            }
        }

        // Create order
        Order order = new Order();
        order.setUserId(request.userId());
        order.setUserName(request.userName());
        order.setUserPhone(request.userPhone());
        order.setShippingAddress(request.shippingAddress());
        order.setNotes(request.notes());
        order.setStatus(OrderStatus.PENDING.name());
        order.setPaymentMethod("CASH_ON_DELIVERY");

        BigDecimal totalAmount = BigDecimal.ZERO;

        for (CartItem cartItem : cartItems) {
            Product product = cartItem.getProduct();
            BigDecimal effectivePrice = product.getEffectivePrice();
            BigDecimal subtotal = effectivePrice.multiply(BigDecimal.valueOf(cartItem.getQuantity()));

            OrderItem orderItem = new OrderItem();
            orderItem.setProductId(product.getId());
            orderItem.setProductName(product.getName());
            orderItem.setProductPrice(effectivePrice);
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setSubtotal(subtotal);

            order.addItem(orderItem);
            totalAmount = totalAmount.add(subtotal);

            // Reduce stock
            product.setStockQuantity(product.getStockQuantity() - cartItem.getQuantity());
            if (product.getStockQuantity() == 0) {
                product.setIsAvailable(false);
            }
            productRepository.save(product);
        }

        order.setTotalAmount(totalAmount);
        Order saved = orderRepository.save(order);

        // Clear cart
        cartItemRepository.deleteByUserId(request.userId());

        return OrderMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public OrderResponse getById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Order not found: " + id));
        return OrderMapper.toResponse(order);
    }

    @Transactional(readOnly = true)
    public Page<OrderResponse> getOrderHistory(String userId, String status, Pageable pageable) {
        if (StringUtils.hasText(status)) {
            return orderRepository
                    .findByUserIdAndStatusAndIsActiveTrueOrderByCreatedAtDesc(userId, status.toUpperCase(), pageable)
                    .map(OrderMapper::toResponse);
        }
        return orderRepository
                .findByUserIdAndIsActiveTrueOrderByCreatedAtDesc(userId, pageable)
                .map(OrderMapper::toResponse);
    }

    @Transactional
    public OrderResponse confirmOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Order not found: " + id));

        if (!OrderStatus.PENDING.name().equals(order.getStatus())) {
            throw new BadRequestException("Only PENDING orders can be confirmed. Current status: " + order.getStatus());
        }

        order.setStatus(OrderStatus.CONFIRMED.name());
        Order updated = orderRepository.save(order);
        return OrderMapper.toResponse(updated);
    }

    @Transactional
    public OrderResponse cancelOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Order not found: " + id));

        String currentStatus = order.getStatus();
        if (OrderStatus.SHIPPED.name().equals(currentStatus)
                || OrderStatus.DELIVERED.name().equals(currentStatus)
                || OrderStatus.CANCELLED.name().equals(currentStatus)) {
            throw new BadRequestException("Cannot cancel order with status: " + currentStatus);
        }

        // Restore stock
        for (OrderItem item : order.getItems()) {
            productRepository.findById(item.getProductId()).ifPresent(product -> {
                product.setStockQuantity(product.getStockQuantity() + item.getQuantity());
                product.setIsAvailable(true);
                productRepository.save(product);
            });
        }

        order.setStatus(OrderStatus.CANCELLED.name());
        Order updated = orderRepository.save(order);
        return OrderMapper.toResponse(updated);
    }

    @Transactional
    public OrderResponse updateStatus(Long id, String newStatus) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Order not found: " + id));

        // Validate new status
        try {
            OrderStatus.valueOf(newStatus.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Invalid order status: " + newStatus);
        }

        order.setStatus(newStatus.toUpperCase());
        Order updated = orderRepository.save(order);
        return OrderMapper.toResponse(updated);
    }
}
