package com.business.tabligbd.takaja.repository;

import com.business.tabligbd.takaja.domain.entity.Takaja;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;

public final class TakajaSpecification {

    private TakajaSpecification() {
        // Utility class - prevent instantiation
    }

    public static Specification<Takaja> withSearchQuery(String q) {
        return (root, query, cb) -> {
            if (!StringUtils.hasText(q)) {
                return null;
            }
            String pattern = "%" + q.toLowerCase() + "%";
            return cb.or(
                    cb.like(cb.lower(root.get("title")), pattern),
                    cb.like(cb.lower(root.get("description")), pattern)
            );
        };
    }

    public static Specification<Takaja> withType(String type) {
        return (root, query, cb) -> {
            if (!StringUtils.hasText(type)) {
                return null;
            }
            return cb.equal(cb.lower(root.get("type")), type.toLowerCase());
        };
    }

    public static Specification<Takaja> withDateFrom(LocalDateTime dateFrom) {
        return (root, query, cb) -> {
            if (dateFrom == null) {
                return null;
            }
            return cb.greaterThanOrEqualTo(root.get("date"), dateFrom);
        };
    }

    public static Specification<Takaja> withDateTo(LocalDateTime dateTo) {
        return (root, query, cb) -> {
            if (dateTo == null) {
                return null;
            }
            return cb.lessThanOrEqualTo(root.get("date"), dateTo);
        };
    }

    public static Specification<Takaja> isActive() {
        return (root, query, cb) -> cb.isTrue(root.get("isActive"));
    }

    /**
     * Build a combined specification for takaja search.
     */
    public static Specification<Takaja> buildSearchSpec(String q, String type, LocalDateTime dateFrom, LocalDateTime dateTo) {
        return Specification.where(withSearchQuery(q))
                .and(withType(type))
                .and(withDateFrom(dateFrom))
                .and(withDateTo(dateTo))
                .and(isActive());
    }
}
