package com.liverpool.customers.application.service;

import java.util.List;
import java.util.Optional;

import com.liverpool.customers.application.port.out.CustomerRepositoryPort;
import com.liverpool.customers.application.port.out.ExternalOrdersGatewayPort;
import com.liverpool.customers.domain.model.Customer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class CustomerServiceTest {

    @Test
    void createCustomer() {
        CustomerRepositoryPort repository = mock(CustomerRepositoryPort.class);
        ExternalOrdersGatewayPort gateway = mock(ExternalOrdersGatewayPort.class);

        CustomerService service = new CustomerService(repository, gateway);

        Customer customer = new Customer(
                "72834", "carlos", "Martínez", "lopez",
                "carlos82@outlook.com", List.of());

        List<String> orders = List.of("9283", "62719");
        Customer expected = customer.withOrders(orders);

        when(repository.findByUserId("72834"))
                .thenReturn(Optional.empty());

        when(gateway.getOrderRefsByUserId("72834"))
                .thenReturn(orders);

        when(repository.save(expected)).thenReturn(expected);

        Customer result = service.create(customer);

        assertEquals(orders, result.orders());
    }
}