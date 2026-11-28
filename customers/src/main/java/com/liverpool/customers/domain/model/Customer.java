package com.liverpool.customers.domain.model;

import java.util.List;

/**
 * Datos del cliente y sus pedidos.
 *
 * @param userId id del cliente
 * @param firstName nombre
 * @param lastName apellido paterno
 * @param secondLastName apellido materno
 * @param email correo
 * @param orders pedidos asociados
 */
public record Customer(
        String userId,
        String firstName,
        String lastName,
        String secondLastName,
        String email,
        List<String> orders) {

    /**
     * Valida los datos del cliente.
     */
    public Customer {
        validateRequired(userId, "Id obligatorio");
        validateRequired(firstName, "Nombre obligatorio");
        validateRequired(lastName, "Campo apellido obligatorio");
        validateRequired(secondLastName, "Segundo apellido obligatorio");
        validateRequired(email, "Email obligatorio");

        if (orders == null) {
            throw new IllegalArgumentException("La lista es nula");
        }

        orders = List.copyOf(orders);
    }

    private static void validateRequired(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(message);
        }
    }

    /**
     * Actualiza los pedidos sin modificar el cliente original.
     *
     * @param newOrders nuevos pedidos
     * @return cliente actualizado
     */
    public Customer withOrders(List<String> newOrders) {
        return new Customer(
                userId,
                firstName,
                lastName,
                secondLastName,
                email,
                newOrders);
    }
}