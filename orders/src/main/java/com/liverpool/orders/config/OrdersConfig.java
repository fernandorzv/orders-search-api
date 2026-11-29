package com.liverpool.orders.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import com.liverpool.orders.adapter.out.http.ExternalOrdersGateway;
import com.liverpool.orders.adapter.out.http.ExternalItemsGateway;
import com.liverpool.orders.application.port.out.ExternalOrdersGatewayPort;
import com.liverpool.orders.application.port.out.ExternalItemsGatewayPort;

import com.liverpool.orders.application.port.in.SearchOrdersUseCase;
import com.liverpool.orders.application.service.SearchOrdersService;

/** Configuracion de Orders. */
@Configuration
public class OrdersConfig {

    /** Configura el cliente HTTP. */
    @Bean
    public RestClient restClient(
            RestClient.Builder builder,
            @Value("${external.mockapi.base-url}") String baseUrl) {

        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();

        factory.setConnectTimeout(5000);
        factory.setReadTimeout(5000);

        return builder
                .baseUrl(baseUrl)
                .requestFactory(factory)
                .build();
    }

    /** Configura el gateway de pedidos. */
    @Bean
    public ExternalOrdersGatewayPort externalOrdersGateway(
            RestClient restClient) {
        return new ExternalOrdersGateway(restClient);
    }

    /** Configura el gateway de productos. */
    @Bean
    public ExternalItemsGatewayPort externalItemsGateway(
            RestClient restClient) {
        return new ExternalItemsGateway(restClient);
    }

    /** Configura el servicio de busqueda. */
    @Bean
    public SearchOrdersUseCase searchOrdersUseCase(
            ExternalOrdersGatewayPort ordersGateway,
            ExternalItemsGatewayPort itemsGateway) {

        return new SearchOrdersService(ordersGateway, itemsGateway);
    }
}