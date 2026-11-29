package com.liverpool.customers.adapter.out.http;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.liverpool.customers.application.exception.ApplicationException;
import com.liverpool.customers.application.port.out.ExternalOrdersGatewayPort;

/**
 * Consulta de pedidos en MockAPI.
 */
public final class ExternalOrdersGateway implements ExternalOrdersGatewayPort {

    private final RestClient restClient;

    /** Recibe el cliente HTTP. */
    public ExternalOrdersGateway(RestClient restClient) {
        this.restClient = restClient;
    }

    /** Busca los pedidos del cliente. */
    @Override
    public List<String> getOrderRefsByUserId(String userId) {
        List<String> orders = new ArrayList<>();

        try {
            ExternalOrder[] response = restClient.get()
                    .uri("/api/v1/pedidos")
                    .retrieve()
                    .body(ExternalOrder[].class);

            if (response == null) {
                throw new ApplicationException.ExternalServiceUnavailable(
                        "Respuesta vacia de pedidos", null);
            }

            for (ExternalOrder order : response) {
                if (userId.equals(order.userId())) {
                    orders.add(order.orderRef());
                }
            }

            return orders;

        } catch (RestClientException e) {
            throw new ApplicationException.ExternalServiceUnavailable(
                    "Servicio de pedidos no disponible", e);
        }
    }

    /** Datos necesarios del pedido externo. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record ExternalOrder(String orderRef, String userId) {
    }
}
