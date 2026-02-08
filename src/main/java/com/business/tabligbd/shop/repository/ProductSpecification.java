package com.business.tabligbd.shop.repository;

import com.business.tabligbd.shop.domain.entity.Product;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

public final class ProductSpecification {

    private ProductSpecification() {}

    public static Specification<Product> withSearchQuery(String q) {
        return (root, query, cb) -> {
            if (!StringUtils.hasText(q)) {
                return null;
            }
            String pattern = "%" + q.toLowerCase() + "%";
            return cb.or(
                    cb.like(cb.lower(root.get("name")), pattern),
                    cb.like(cb.lower(root.get("description")), pattern)
            );
        };
    }

    public static Specification<Product> withCategory(String category) {
        return (root, query, cb) -> {
            if (!StringUtils.hasText(category)) {
                return null;
            }
            return cb.equal(root.get("category"), category.toUpperCase());
        };
    }

    public static Specification<Product> isAvailable() {
        return (root, query, cb) -> cb.isTrue(root.get("isAvailable"));
    }

    public static Specification<Product> isActive() {
        return (root, query, cb) -> cb.isTrue(root.get("isActive"));
    }

    /**
     * Build a combined specification for product search.
     */
    public static Specification<Product> buildSearchSpec(String q, String category) {
        return Specification.where(withSearchQuery(q))
                .and(withCategory(category))
                .and(isAvailable())
                .and(isActive());
    }
}
