package com.liverpool.orders.adapter.out.http;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.liverpool.orders.application.model.ExternalOrder;
import com.liverpool.orders.application.port.out.ExternalOrdersGatewayPort;

/** Consulta los pedidos en MockAPI. */
public final class ExternalOrdersGateway implements ExternalOrdersGatewayPort {

    private final RestClient restClient;

    /** Recibe el cliente HTTP. */
    public ExternalOrdersGateway(RestClient restClient) {
        this.restClient = restClient;
    }

    /** Recupera los pedidos externos. */
    @Override
    public List<ExternalOrder> findAll() {
        OrderDto[] response = restClient.get()
                .uri("/api/v1/pedidos")
                .retrieve()
                .body(OrderDto[].class);

        if (response == null) {
            throw new RestClientException("Respuesta vacia de pedidos");
        }

        List<ExternalOrder> orders = new ArrayList<>();

        for (OrderDto order : response) {
            orders.add(order.toDomain());
        }

        return orders;
    }

    /** Datos recibidos de MockAPI. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record OrderDto(
            String orderRef,
            String userId,
            String canal,
            String orderStatus,
            String storeName,
            List<String> items) {

        ExternalOrder toDomain() {
            return new ExternalOrder(
                    orderRef, userId, canal,
                    orderStatus, storeName, items);
        }
    }
}
