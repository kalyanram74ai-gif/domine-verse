package com.domainverse.specification.cybersecurity;

import com.domainverse.entity.cybersecurity.SecurityIncident;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public final class SecurityIncidentSpecifications {

    private SecurityIncidentSpecifications() {}

    public static Specification<SecurityIncident> isActive() {
        return (root, query, cb) -> cb.equal(root.get("isActive"), true);
    }

    public static Specification<SecurityIncident> isInactive() {
        return (root, query, cb) -> cb.equal(root.get("isActive"), false);
    }

    public static Specification<SecurityIncident> hasId(Long id) {
        return (root, query, cb) -> id == null ? cb.conjunction() : cb.equal(root.get("id"), id);
    }

    public static Specification<SecurityIncident> idIn(List<Long> ids) {
        return (root, query, cb) -> {
            if (ids == null || ids.isEmpty()) return cb.conjunction();
            return root.get("id").in(ids);
        };
    }

    public static Specification<SecurityIncident> createdAfter(java.time.LocalDateTime date) {
        return (root, query, cb) -> date == null ? cb.conjunction()
                : cb.greaterThanOrEqualTo(root.get("createdAt"), date);
    }

    public static Specification<SecurityIncident> createdBefore(java.time.LocalDateTime date) {
        return (root, query, cb) -> date == null ? cb.conjunction()
                : cb.lessThanOrEqualTo(root.get("createdAt"), date);
    }

    public static Specification<SecurityIncident> createdBetween(java.time.LocalDateTime from, java.time.LocalDateTime to) {
        return (root, query, cb) -> {
            List<Predicate> preds = new ArrayList<>();
            if (from != null) preds.add(cb.greaterThanOrEqualTo(root.get("createdAt"), from));
            if (to != null) preds.add(cb.lessThanOrEqualTo(root.get("createdAt"), to));
            return preds.isEmpty() ? cb.conjunction() : cb.and(preds.toArray(new Predicate[0]));
        };
    }

    public static Specification<SecurityIncident> updatedAfter(java.time.LocalDateTime date) {
        return (root, query, cb) -> date == null ? cb.conjunction()
                : cb.greaterThanOrEqualTo(root.get("updatedAt"), date);
    }

    public static Specification<SecurityIncident> combine(Specification<SecurityIncident>... specs) {
        Specification<SecurityIncident> result = null;
        for (Specification<SecurityIncident> s : specs) {
            if (s == null) continue;
            result = result == null ? s : result.and(s);
        }
        return result != null ? result : (root, query, cb) -> cb.conjunction();
    }
}
