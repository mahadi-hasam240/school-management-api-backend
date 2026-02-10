package com.business.tabligbd.mosque.repository;

import com.business.tabligbd.mosque.domain.entity.Mosque;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

public final class MosqueSpecification {

    private MosqueSpecification() {
        // Utility class - prevent instantiation
    }

    public static Specification<Mosque> withSearchQuery(String q) {
        return (root, query, cb) -> {
            if (!StringUtils.hasText(q)) {
                return null;
            }
            String pattern = "%" + q.toLowerCase() + "%";
            return cb.or(
                    cb.like(cb.lower(root.get("name")), pattern),
                    cb.like(cb.lower(root.get("address")), pattern),
                    cb.like(cb.lower(root.get("description")), pattern),
                    cb.like(cb.lower(root.get("imam")), pattern)
            );
        };
    }

    public static Specification<Mosque> withDistrict(String district) {
        return (root, query, cb) -> {
            if (!StringUtils.hasText(district)) {
                return null;
            }
            return cb.equal(cb.lower(root.get("district")), district.toLowerCase());
        };
    }

    public static Specification<Mosque> withHalka(String halka) {
        return (root, query, cb) -> {
            if (!StringUtils.hasText(halka)) {
                return null;
            }
            return cb.equal(cb.lower(root.get("halka")), halka.toLowerCase());
        };
    }

    public static Specification<Mosque> withCity(String city) {
        return (root, query, cb) -> {
            if (!StringUtils.hasText(city)) {
                return null;
            }
            return cb.equal(cb.lower(root.get("city")), city.toLowerCase());
        };
    }

    public static Specification<Mosque> isActive() {
        return (root, query, cb) -> cb.isTrue(root.get("isActive"));
    }

    /**
     * Build a combined specification for mosque search.
     */
    public static Specification<Mosque> buildSearchSpec(String q, String district, String halka, String city) {
        return Specification.where(withSearchQuery(q))
                .and(withDistrict(district))
                .and(withHalka(halka))
                .and(withCity(city))
                .and(isActive());
    }
}
