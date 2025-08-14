package com.mytheresa.products_api.application.service.utils;

import org.junit.jupiter.api.Test;
import org.springframework.data.domain.Sort;

import static org.junit.jupiter.api.Assertions.*;

class SortUtilsTest {

    @Test
    void shouldParseAsc() {
        assertEquals(Sort.Direction.ASC, SortUtils.parseDirection("asc", Sort.Direction.DESC));
    }

    @Test
    void shouldParseDesc() {
        assertEquals(Sort.Direction.DESC, SortUtils.parseDirection("desc", Sort.Direction.ASC));
    }

    @Test
    void shouldReturnDefaultIfNull() {
        assertEquals(Sort.Direction.DESC, SortUtils.parseDirection(null, Sort.Direction.DESC));
    }

    @Test
    void shouldThrowForInvalidDirection() {
        assertThrows(
                InvalidSortDirectionException.class,
                () -> SortUtils.parseDirection("wrong", Sort.Direction.ASC)
        );
    }
}