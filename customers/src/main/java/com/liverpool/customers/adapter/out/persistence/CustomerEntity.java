package com.liverpool.customers.adapter.out.persistence;

import java.util.List;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.FieldType;
import org.springframework.data.mongodb.core.mapping.MongoId;

import com.liverpool.customers.domain.model.Customer;

/**
 * Datos del cliente en MongoDB.
 */
@Document(collection = "clientes")
public record CustomerEntity(
        @MongoId(FieldType.STRING) String userId,
        String nombre,
        String apellidoPaterno,
        String apellidoMaterno,
        String correo,
        List<String> orders) {

    /** Convierte el cliente a documento. */
    public static CustomerEntity from(Customer customer) {
        return new CustomerEntity(
                customer.userId(),
                customer.firstName(),
                customer.lastName(),
                customer.secondLastName(),
                customer.email(),
                customer.orders());
    }

    /** Convierte el documento a cliente. */
    public Customer toDomain() {
        return new Customer(
                userId,
                nombre,
                apellidoPaterno,
                apellidoMaterno,
                correo,
                orders);
    }
}