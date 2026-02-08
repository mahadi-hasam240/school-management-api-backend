package com.business.tabligbd.shop.mapper;

import com.business.tabligbd.shop.domain.dto.response.ProductResponse;
import com.business.tabligbd.shop.domain.entity.Product;
import com.business.tabligbd.shop.domain.enums.ProductCategory;

public final class ProductMapper {

    private ProductMapper() {}

    public static ProductResponse toResponse(Product p) {
        String categoryBangla = getCategoryBangla(p.getCategory());

        return new ProductResponse(
                p.getId(),
                p.getName(),
                p.getDescription(),
                p.getPrice(),
                p.getDiscountPrice(),
                p.getEffectivePrice(),
                p.getImageUrl(),
                p.getCategory(),
                categoryBangla,
                p.getStockQuantity(),
                p.getIsAvailable(),
                p.getCreatedAt(),
                p.getUpdatedAt()
        );
    }

    private static String getCategoryBangla(String category) {
        if (category == null) return null;
        try {
            return ProductCategory.valueOf(category).getBanglaName();
        } catch (IllegalArgumentException e) {
            return category;
        }
    }
}
