package com.liverpool.customers.application.port.out;

import java.util.Optional;

import com.liverpool.customers.domain.model.Customer;

/**
 * Operaciones de persistencia de clientes.
 */
public interface CustomerRepositoryPort {

    /** Guarda un cliente. */
    Customer save(Customer customer);

    /** Busca un cliente por su userId. */
    Optional<Customer> findByUserId(String userId);

    /** Elimina un cliente por su userId. */
    boolean deleteByUserId(String userId);
}