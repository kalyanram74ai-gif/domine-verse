package com.domainverse.specification.fintech;

import com.domainverse.entity.fintech.Wallet;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public final class WalletSpecifications {

    private WalletSpecifications() {}

    public static Specification<Wallet> isActive() {
        return (root, query, cb) -> cb.equal(root.get("isActive"), true);
    }

    public static Specification<Wallet> isInactive() {
        return (root, query, cb) -> cb.equal(root.get("isActive"), false);
    }

    public static Specification<Wallet> hasId(Long id) {
        return (root, query, cb) -> id == null ? cb.conjunction() : cb.equal(root.get("id"), id);
    }

    public static Specification<Wallet> idIn(List<Long> ids) {
        return (root, query, cb) -> {
            if (ids == null || ids.isEmpty()) return cb.conjunction();
            return root.get("id").in(ids);
        };
    }

    public static Specification<Wallet> createdAfter(java.time.LocalDateTime date) {
        return (root, query, cb) -> date == null ? cb.conjunction()
                : cb.greaterThanOrEqualTo(root.get("createdAt"), date);
    }

    public static Specification<Wallet> createdBefore(java.time.LocalDateTime date) {
        return (root, query, cb) -> date == null ? cb.conjunction()
                : cb.lessThanOrEqualTo(root.get("createdAt"), date);
    }

    public static Specification<Wallet> createdBetween(java.time.LocalDateTime from, java.time.LocalDateTime to) {
        return (root, query, cb) -> {
            List<Predicate> preds = new ArrayList<>();
            if (from != null) preds.add(cb.greaterThanOrEqualTo(root.get("createdAt"), from));
            if (to != null) preds.add(cb.lessThanOrEqualTo(root.get("createdAt"), to));
            return preds.isEmpty() ? cb.conjunction() : cb.and(preds.toArray(new Predicate[0]));
        };
    }

    public static Specification<Wallet> updatedAfter(java.time.LocalDateTime date) {
        return (root, query, cb) -> date == null ? cb.conjunction()
                : cb.greaterThanOrEqualTo(root.get("updatedAt"), date);
    }

    public static Specification<Wallet> combine(Specification<Wallet>... specs) {
        Specification<Wallet> result = null;
        for (Specification<Wallet> s : specs) {
            if (s == null) continue;
            result = result == null ? s : result.and(s);
        }
        return result != null ? result : (root, query, cb) -> cb.conjunction();
    }
}
