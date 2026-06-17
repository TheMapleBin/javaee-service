package com.tjb.tms.common.volcengine;

import org.springframework.util.StringUtils;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Helpers for Volcengine VikingDB scalar filter expressions.
 */
public final class VikingDbFilters {
    private static final String OP = "op";
    private static final String FIELD = "field";
    private static final String CONDS = "conds";

    private VikingDbFilters() {
    }

    public static Map<String, Object> publicOrOwnedByUser(String userId) {
        if (!StringUtils.hasText(userId)) {
            throw new IllegalArgumentException("userId must not be blank");
        }
        return or(
                must("isPublic", true),
                and(
                        must("isPublic", false),
                        must("userId", userId.trim())
                )
        );
    }

    public static Map<String, Object> must(String field, Object... conds) {
        if (!StringUtils.hasText(field)) {
            throw new IllegalArgumentException("field must not be blank");
        }
        if (conds == null || conds.length == 0) {
            throw new IllegalArgumentException("conds must not be empty");
        }
        Map<String, Object> filter = base("must");
        filter.put(FIELD, field);
        filter.put(CONDS, List.of(conds));
        return filter;
    }

    @SafeVarargs
    public static Map<String, Object> and(Map<String, Object>... conds) {
        return logical("and", conds);
    }

    @SafeVarargs
    public static Map<String, Object> or(Map<String, Object>... conds) {
        return logical("or", conds);
    }

    @SafeVarargs
    private static Map<String, Object> logical(String op, Map<String, Object>... conds) {
        if (conds == null || conds.length == 0) {
            throw new IllegalArgumentException("conds must not be empty");
        }
        Map<String, Object> filter = base(op);
        filter.put(CONDS, List.of(conds));
        return filter;
    }

    private static Map<String, Object> base(String op) {
        Map<String, Object> filter = new LinkedHashMap<>();
        filter.put(OP, op);
        return filter;
    }
}
