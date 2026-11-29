package com.liverpool.orders.application.port.in;

import java.util.List;

/** Busqueda de pedidos. */
public interface SearchOrdersUseCase {

    /** Busca pedidos por texto. */
    List<SearchResult> search(String query);

    /** Pedido encontrado. */
    record SearchResult(
            String orderRef,
            String canal,
            String orderStatus,
            List<SearchItem> items) {
    }

    /** Producto asociado al pedido. */
    record SearchItem(
            String itemId,
            Integer quantity,
            String displayName) {
    }
}