package com.liverpool.orders.domain.service;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

/** Pruebas de busqueda flexible. */
class FlexibleMatcherTest {

    @Test
    void matchesText() {
        assertTrue(FlexibleMatcher.matches("levis", "Pantalón Levi´s"));
        assertTrue(FlexibleMatcher.matches("santa fe", "L SANTA FE"));
    }

    @Test
    void matchesPrefixes() {
        assertTrue(FlexibleMatcher.matches("panta", "Pantalón"));
        assertTrue(FlexibleMatcher.matches("3010091", "3010091676"));
        assertTrue(FlexibleMatcher.matches("2025 12", "2025-12-06"));
    }

    @Test
    void matchesTypos() {
        assertTrue(FlexibleMatcher.matches("celular", "Celula iPhone 14"));
        assertTrue(FlexibleMatcher.matches("computadroa", "computadora"));
    }

    @Test
    void rejectsInvalidMatches() {
        assertFalse(FlexibleMatcher.matches("zzzz", "Pantalón"));
        assertFalse(FlexibleMatcher.matches("2026", "2025"));
        assertFalse(FlexibleMatcher.matches("fa", "fe"));
    }
}