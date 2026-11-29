package com.liverpool.orders.domain.service;

import org.apache.commons.text.similarity.LevenshteinDistance;

/** Compara textos de forma flexible. */
public final class FlexibleMatcher {

    private FlexibleMatcher() {
    }

    /** Comprueba si un texto coincide con la busqueda. */
    public static boolean matches(String query, String text) {
        String search = TextNormalizer.normalize(query);
        String target = TextNormalizer.normalize(text);

        if (search.isEmpty() || target.isEmpty()) {
            return false;
        }

        String[] searchTokens = search.split(" ");
        String[] targetTokens = target.split(" ");

        for (String searchToken : searchTokens) {
            boolean found = false;

            for (String targetToken : targetTokens) {
                if (matchesToken(searchToken, targetToken)) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                return false;
            }
        }

        return true;
    }

    /** Compara dos palabras de la busqueda. */
    private static boolean matchesToken(String query, String text) {
        if (text.startsWith(query)) {
            return true;
        }

        if (query.length() < 4 || query.matches("\\p{N}+")) {
            return false;
        }

        int threshold = query.length() < 8 ? 1 : 2;
        LevenshteinDistance distance = new LevenshteinDistance(threshold);

        if (distance.apply(query, text) >= 0) {
            return true;
        }

        if (text.length() > query.length()) {
            String prefix = text.substring(0, query.length());
            return distance.apply(query, prefix) >= 0;
        }

        return false;
    }
}