package com.liverpool.orders.application.model;

/** Datos del producto externo. */
public record ExternalItem(
        String itemId,
        Integer quantity,
        String displayName) {
}
