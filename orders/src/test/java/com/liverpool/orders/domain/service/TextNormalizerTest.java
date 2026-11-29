package com.liverpool.orders.domain.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Pruebas de normalizacion de textos. */
class TextNormalizerTest {

    @Test
    void removesAccents() {
        assertEquals("pantalon levis",
                TextNormalizer.normalize("Pantalón Levi´s"));

        assertEquals("levis",
                TextNormalizer.normalize("levis"));
    }

    @Test
    void removesExtraSpaces() {
        assertEquals("l santa fe",
                TextNormalizer.normalize("L  SANTA FE"));

        assertEquals("santa fe",
                TextNormalizer.normalize("santa fe"));
    }

    @Test
    void replacesSymbols() {
        assertEquals("2025 12 06",
                TextNormalizer.normalize("2025-12-06"));

        assertEquals("2025 12",
                TextNormalizer.normalize("2025 12"));
    }

    @Test
    void handlesEmptyText() {
        assertEquals("", TextNormalizer.normalize(""));
        assertEquals("", TextNormalizer.normalize(null));
    }
}