package com.liverpool.customers.application.port.in;

import com.liverpool.customers.domain.model.Customer;

/**
 * Operaciones para gestionar clientes.
 */
public interface CustomerUseCase {

    /** Crea un cliente y llena sus pedidos. */
    Customer create(Customer customer);

    /** Busca un cliente por su userId. */
    Customer getByUserId(String userId);

    /** Actualiza los datos de un cliente y refresca sus pedidos. */
    Customer update(Customer customer);

    /** Elimina un cliente. */
    void delete(String userId);
}