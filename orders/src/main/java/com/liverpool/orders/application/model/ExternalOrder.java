package com.liverpool.orders.application.model;

import java.util.List;

/** Datos del pedido externo. */
public record ExternalOrder(
        String orderRef,
        String userId,
        String canal,
        String orderStatus,
        String storeName,
        List<String> itemIds) {
}