package com.business.tabligbd.shop.api;

import com.business.tabligbd.common.builder.ApiResponseBuilder;
import com.business.tabligbd.common.response.ApiResponse;
import com.business.tabligbd.shop.domain.dto.request.AddToCartRequest;
import com.business.tabligbd.shop.domain.dto.request.UpdateCartRequest;
import com.business.tabligbd.shop.domain.dto.response.CartResponse;
import com.business.tabligbd.shop.service.CartService;
import com.business.tabligbd.shop.utils.AppUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequiredArgsConstructor
@RequestMapping(AppUtils.BASE_URL + "/cart")
@Tag(name = "Shop - Cart", description = "কার্ট ব্যবস্থাপনা APIs")
public class CartResource {

    private final CartService cartService;

    @GetMapping
    public ResponseEntity<ApiResponse<CartResponse>> getCart(@RequestParam String userId) {
        return ResponseEntity.ok(ApiResponseBuilder.success(cartService.getCart(userId)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CartResponse>> addToCart(@Valid @RequestBody AddToCartRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseBuilder.success(cartService.addToCart(request)));
    }

    @PutMapping("/{cartItemId}")
    public ResponseEntity<ApiResponse<CartResponse>> updateCartItem(
            @PathVariable Long cartItemId,
            @Valid @RequestBody UpdateCartRequest request
    ) {
        return ResponseEntity.ok(ApiResponseBuilder.success(cartService.updateCartItem(cartItemId, request)));
    }

    @DeleteMapping("/{cartItemId}")
    public ResponseEntity<ApiResponse<CartResponse>> removeCartItem(@PathVariable Long cartItemId) {
        return ResponseEntity.ok(ApiResponseBuilder.success(cartService.removeCartItem(cartItemId)));
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> clearCart(@RequestParam String userId) {
        cartService.clearCart(userId);
        return ResponseEntity.noContent().build();
    }
}
