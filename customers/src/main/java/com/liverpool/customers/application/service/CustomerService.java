package com.liverpool.customers.application.service;

import java.util.List;
import java.util.Optional;

import com.liverpool.customers.application.exception.ApplicationException;
import com.liverpool.customers.application.port.in.CustomerUseCase;
import com.liverpool.customers.application.port.out.CustomerRepositoryPort;
import com.liverpool.customers.application.port.out.ExternalOrdersGatewayPort;
import com.liverpool.customers.domain.model.Customer;

/**
 * Servicio de clientes.
 */
public final class CustomerService implements CustomerUseCase {

    private final CustomerRepositoryPort repository;
    private final ExternalOrdersGatewayPort ordersGateway;

    /** Recibe las dependencias del servicio. */
    public CustomerService(
            CustomerRepositoryPort repository,
            ExternalOrdersGatewayPort ordersGateway) {
        this.repository = repository;
        this.ordersGateway = ordersGateway;
    }

    /** Crea un cliente con sus pedidos. */
    @Override
    public Customer create(Customer customer) {
        if (repository.findByUserId(customer.userId()).isPresent()) {
            throw new ApplicationException.AlreadyExists(
                    "Cliente duplicado: " + customer.userId());
        }

        return saveWithOrders(customer);
    }

    /** Busca un cliente por su userId. */
    @Override
    public Customer getByUserId(String userId) {
        Optional<Customer> customer = repository.findByUserId(userId);

        if (customer.isEmpty()) {
            throw new ApplicationException.NotFound(
                    "Cliente no encontrado: " + userId);
        }

        return customer.get();
    }

    /** Actualiza el cliente y sus pedidos. */
    @Override
    public Customer update(Customer customer) {
        getByUserId(customer.userId());

        return saveWithOrders(customer);
    }

    private Customer saveWithOrders(Customer customer) {
        List<String> orders = ordersGateway.getOrderRefsByUserId(
                customer.userId());

        return repository.save(customer.withOrders(orders));
    }

    /** Elimina un cliente existente. */
    @Override
    public void delete(String userId) {
        if (!repository.deleteByUserId(userId)) {
            throw new ApplicationException.NotFound(
                    "Cliente no encontrado: " + userId);
        }
    }
}