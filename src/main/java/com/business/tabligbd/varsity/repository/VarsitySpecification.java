package com.business.tabligbd.varsity.repository;

import com.business.tabligbd.varsity.domain.entity.Varsity;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

public final class VarsitySpecification {

    private VarsitySpecification() {
        // Utility class - prevent instantiation
    }

    public static Specification<Varsity> withSearchQuery(String q) {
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

    public static Specification<Varsity> withDistrictId(String districtId) {
        return (root, query, cb) -> {
            if (!StringUtils.hasText(districtId)) {
                return null;
            }
            return cb.equal(cb.lower(root.get("districtId")), districtId.toLowerCase());
        };
    }

    public static Specification<Varsity> isActive() {
        return (root, query, cb) -> cb.isTrue(root.get("isActive"));
    }

    /**
     * Build a combined specification for varsity search.
     */
    public static Specification<Varsity> buildSearchSpec(String q, String districtId) {
        return Specification.where(withSearchQuery(q))
                .and(withDistrictId(districtId))
                .and(isActive());
    }
}
