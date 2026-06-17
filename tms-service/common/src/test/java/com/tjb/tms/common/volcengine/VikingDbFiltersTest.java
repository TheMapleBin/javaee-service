package com.tjb.tms.common.volcengine;

import com.google.gson.Gson;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class VikingDbFiltersTest {
    private final Gson gson = new Gson();

    @Test
    void publicOrOwnedByUserBuildsFilterExpression() {
        String expected = """
                {"op":"or","conds":[{"op":"must","field":"isPublic","conds":[true]},{"op":"and","conds":[{"op":"must","field":"isPublic","conds":[false]},{"op":"must","field":"userId","conds":["10000"]}]}]}""";

        assertEquals(expected, gson.toJson(VikingDbFilters.publicOrOwnedByUser("10000")));
    }

    @Test
    void publicOrOwnedByUserRejectsBlankUserId() {
        assertThrows(IllegalArgumentException.class, () -> VikingDbFilters.publicOrOwnedByUser(" "));
    }
}
