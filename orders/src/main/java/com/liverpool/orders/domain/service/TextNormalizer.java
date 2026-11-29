package com.liverpool.orders.domain.service;

import java.text.Normalizer;
import java.util.Locale;

/** Normaliza textos para la busqueda. */
public final class TextNormalizer {

    private TextNormalizer() {
    }

    /** Limpia el texto recibido. */
    public static String normalize(String text) {
        if (text == null) {
            return "";
        }

        text = text.toLowerCase(Locale.ROOT);
        text = Normalizer.normalize(text, Normalizer.Form.NFD);
        text = text.replaceAll("\\p{M}+", "");
        text = text.replaceAll("[´`'’]", "");
        text = text.replaceAll("[^\\p{L}\\p{N}]", " ");
        text = text.replaceAll("\\s+", " ");

        return text.trim();
    }
}