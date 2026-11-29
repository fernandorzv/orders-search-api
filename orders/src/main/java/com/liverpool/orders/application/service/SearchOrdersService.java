package com.liverpool.orders.application.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.liverpool.orders.application.model.ExternalOrder;
import com.liverpool.orders.application.model.ExternalItem;
import com.liverpool.orders.application.port.in.SearchOrdersUseCase;
import com.liverpool.orders.application.port.out.ExternalOrdersGatewayPort;
import com.liverpool.orders.application.port.out.ExternalItemsGatewayPort;
import com.liverpool.orders.domain.service.FlexibleMatcher;

/** Servicio de busqueda de pedidos. */
public final class SearchOrdersService implements SearchOrdersUseCase {

    private final ExternalOrdersGatewayPort ordersGateway;
    private final ExternalItemsGatewayPort itemsGateway;

    /** Recibe los servicios externos. */
    public SearchOrdersService(
            ExternalOrdersGatewayPort ordersGateway,
            ExternalItemsGatewayPort itemsGateway) {

        this.ordersGateway = ordersGateway;
        this.itemsGateway = itemsGateway;
    }

    /** Busca pedidos y sus productos. */
    @Override
    public List<SearchResult> search(String query) {
        List<SearchResult> results = new ArrayList<>();

        if (query == null || query.isBlank()) {
            return results;
        }

        List<ExternalOrder> orders = ordersGateway.findAll();
        Map<String, ExternalItem> items = new HashMap<>();

        for (ExternalItem item : itemsGateway.findAll()) {
            items.put(item.itemId(), item);
        }

        for (ExternalOrder order : orders) {
            List<SearchItem> orderItems = new ArrayList<>();

            boolean matches =
                    FlexibleMatcher.matches(query, order.orderRef())
                    || FlexibleMatcher.matches(query, order.orderStatus())
                    || FlexibleMatcher.matches(query, order.storeName());

            for (String itemId : order.itemIds()) {
                ExternalItem item = items.get(itemId);

                if (item == null) {
                    orderItems.add(new SearchItem(itemId, null, null));
                } else {
                    orderItems.add(new SearchItem(
                            itemId, item.quantity(), item.displayName()));

                    if (FlexibleMatcher.matches(query, item.displayName())) {
                        matches = true;
                    }
                }
            }

            if (matches) {
                results.add(new SearchResult(
                        order.orderRef(),
                        order.canal(),
                        order.orderStatus(),
                        orderItems));
            }
        }

        return results;
    }
}