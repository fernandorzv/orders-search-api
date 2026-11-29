package com.liverpool.orders.application.port.out;

import java.util.List;

import com.liverpool.orders.application.model.ExternalOrder;

/** Consulta de pedidos externos. */
public interface ExternalOrdersGatewayPort {

    /** Recupera los pedidos. */
    List<ExternalOrder> findAll();
}