package com.business.tabligbd.shamana.repository;

import com.business.tabligbd.shamana.domain.entity.Shamana;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

public final class ShamanaSpecification {

    private ShamanaSpecification() {}

    public static Specification<Shamana> withSearchQuery(String q) {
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

    public static Specification<Shamana> isAvailable(Boolean available) {
        return (root, query, cb) -> {
            if (available == null) {
                return null;
            }
            return cb.equal(root.get("isAvailable"), available);
        };
    }

    public static Specification<Shamana> isActive() {
        return (root, query, cb) -> cb.isTrue(root.get("isActive"));
    }

    public static Specification<Shamana> buildSearchSpec(String q, Boolean available) {
        return Specification.where(withSearchQuery(q))
                .and(isAvailable(available))
                .and(isActive());
    }
}
