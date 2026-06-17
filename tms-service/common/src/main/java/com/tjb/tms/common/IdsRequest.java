package com.tjb.tms.common;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * @author tjb
 * @since 2026-05-14
 */
@Data
public class IdsRequest implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260514L;

    private Integer id;
    private List<Integer> ids;

    public List<Integer> normalizedIds() {
        if (ids != null && !ids.isEmpty()) {
            return ids;
        }
        List<Integer> result = new ArrayList<>();
        if (id != null) {
            result.add(id);
        }
        return result;
    }
}