package com.liverpool.customers.application.port.out;

import java.util.List;

/**
 * Consulta de pedidos externos.
 */
public interface ExternalOrdersGatewayPort {

    /** Obtiene los orderRef asociados al cliente. */
    List<String> getOrderRefsByUserId(String userId);
}