package com.domainverse.specification.legal;

import com.domainverse.entity.legal.CaseDocument;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public final class CaseDocumentSpecifications {

    private CaseDocumentSpecifications() {}

    public static Specification<CaseDocument> isActive() {
        return (root, query, cb) -> cb.equal(root.get("isActive"), true);
    }

    public static Specification<CaseDocument> isInactive() {
        return (root, query, cb) -> cb.equal(root.get("isActive"), false);
    }

    public static Specification<CaseDocument> hasId(Long id) {
        return (root, query, cb) -> id == null ? cb.conjunction() : cb.equal(root.get("id"), id);
    }

    public static Specification<CaseDocument> idIn(List<Long> ids) {
        return (root, query, cb) -> {
            if (ids == null || ids.isEmpty()) return cb.conjunction();
            return root.get("id").in(ids);
        };
    }

    public static Specification<CaseDocument> createdAfter(java.time.LocalDateTime date) {
        return (root, query, cb) -> date == null ? cb.conjunction()
                : cb.greaterThanOrEqualTo(root.get("createdAt"), date);
    }

    public static Specification<CaseDocument> createdBefore(java.time.LocalDateTime date) {
        return (root, query, cb) -> date == null ? cb.conjunction()
                : cb.lessThanOrEqualTo(root.get("createdAt"), date);
    }

    public static Specification<CaseDocument> createdBetween(java.time.LocalDateTime from, java.time.LocalDateTime to) {
        return (root, query, cb) -> {
            List<Predicate> preds = new ArrayList<>();
            if (from != null) preds.add(cb.greaterThanOrEqualTo(root.get("createdAt"), from));
            if (to != null) preds.add(cb.lessThanOrEqualTo(root.get("createdAt"), to));
            return preds.isEmpty() ? cb.conjunction() : cb.and(preds.toArray(new Predicate[0]));
        };
    }

    public static Specification<CaseDocument> updatedAfter(java.time.LocalDateTime date) {
        return (root, query, cb) -> date == null ? cb.conjunction()
                : cb.greaterThanOrEqualTo(root.get("updatedAt"), date);
    }

    public static Specification<CaseDocument> combine(Specification<CaseDocument>... specs) {
        Specification<CaseDocument> result = null;
        for (Specification<CaseDocument> s : specs) {
            if (s == null) continue;
            result = result == null ? s : result.and(s);
        }
        return result != null ? result : (root, query, cb) -> cb.conjunction();
    }
}
