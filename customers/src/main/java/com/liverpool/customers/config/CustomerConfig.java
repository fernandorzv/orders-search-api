package com.liverpool.customers.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import com.liverpool.customers.adapter.out.http.ExternalOrdersGateway;
import com.liverpool.customers.application.port.in.CustomerUseCase;
import com.liverpool.customers.application.port.out.CustomerRepositoryPort;
import com.liverpool.customers.application.port.out.ExternalOrdersGatewayPort;
import com.liverpool.customers.application.service.CustomerService;

/**
 * Configuracion de Customers.
 */
@Configuration
public class CustomerConfig {

    /** Configura la consulta de pedidos externos. */
    @Bean
    public ExternalOrdersGatewayPort externalOrdersGateway(
            RestClient.Builder builder,
            @Value("${external.orders.base-url}") String baseUrl) {

        SimpleClientHttpRequestFactory factory =
                new SimpleClientHttpRequestFactory();

        factory.setConnectTimeout(5000);
        factory.setReadTimeout(5000);

        RestClient restClient = builder
                .baseUrl(baseUrl)
                .requestFactory(factory)
                .build();

        return new ExternalOrdersGateway(restClient);
    }

    /** Configura el servicio de clientes. */
    @Bean
    public CustomerUseCase customerUseCase(
            CustomerRepositoryPort repository,
            ExternalOrdersGatewayPort gateway) {

        return new CustomerService(repository, gateway);
    }
}