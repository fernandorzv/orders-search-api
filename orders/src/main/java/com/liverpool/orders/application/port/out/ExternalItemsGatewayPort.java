package com.liverpool.orders.application.port.out;

import java.util.List;

import com.liverpool.orders.application.model.ExternalItem;

/** Consulta de productos externos. */
public interface ExternalItemsGatewayPort {

    /** Recupera los productos. */
    List<ExternalItem> findAll();
}