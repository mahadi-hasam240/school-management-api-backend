package com.business.tabligbd.madrasha.repository;

import com.business.tabligbd.madrasha.domain.entity.Madrasha;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

public final class MadrashaSpecification {

    private MadrashaSpecification() {
        // Utility class - prevent instantiation
    }

    public static Specification<Madrasha> withSearchQuery(String q) {
        return (root, query, cb) -> {
            if (!StringUtils.hasText(q)) {
                return null;
            }
            String pattern = "%" + q.toLowerCase() + "%";
            return cb.or(
                    cb.like(cb.lower(root.get("name")), pattern),
                    cb.like(cb.lower(root.get("address")), pattern),
                    cb.like(cb.lower(root.get("location")), pattern)
            );
        };
    }

    public static Specification<Madrasha> withDistrictId(String districtId) {
        return (root, query, cb) -> {
            if (!StringUtils.hasText(districtId)) {
                return null;
            }
            return cb.equal(cb.lower(root.get("districtId")), districtId.toLowerCase());
        };
    }

    public static Specification<Madrasha> isActive() {
        return (root, query, cb) -> cb.isTrue(root.get("isActive"));
    }

    /**
     * Build a combined specification for madrasha search.
     */
    public static Specification<Madrasha> buildSearchSpec(String q, String districtId) {
        return Specification.where(withSearchQuery(q))
                .and(withDistrictId(districtId))
                .and(isActive());
    }
}
