package com.liverpool.orders.adapter.out.http;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.liverpool.orders.application.model.ExternalItem;
import com.liverpool.orders.application.port.out.ExternalItemsGatewayPort;

/** Consulta los productos en MockAPI. */
public final class ExternalItemsGateway implements ExternalItemsGatewayPort {

    private final RestClient restClient;

    /** Recibe el cliente HTTP. */
    public ExternalItemsGateway(RestClient restClient) {
        this.restClient = restClient;
    }

    /** Recupera los productos externos. */
    @Override
    public List<ExternalItem> findAll() {
        ItemDto[] response = restClient.get()
                .uri("/api/v1/items")
                .retrieve()
                .body(ItemDto[].class);

        if (response == null) {
            throw new RestClientException("Respuesta vacia de productos");
        }

        List<ExternalItem> items = new ArrayList<>();

        for (ItemDto item : response) {
            items.add(item.toDomain());
        }

        return items;
    }

    /** Datos recibidos de MockAPI. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record ItemDto(
            String itemId,
            Integer quantity,
            String displayName) {

        ExternalItem toDomain() {
            return new ExternalItem(itemId, quantity, displayName);
        }
    }
}