package com.liverpool.customers.adapter.out.persistence;

import java.util.Optional;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Repository;

import com.liverpool.customers.application.port.out.CustomerRepositoryPort;
import com.liverpool.customers.domain.model.Customer;

/**
 * Persistencia de clientes en MongoDB.
 */
@Repository
public final class CustomerRepositoryAdapter implements CustomerRepositoryPort {

    private final MongoTemplate mongoTemplate;

    /** Recibe la conexion a Mongo. */
    public CustomerRepositoryAdapter(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    /** Guarda un cliente. */
    @Override
    public Customer save(Customer customer) {
        CustomerEntity entity = CustomerEntity.from(customer);

        return mongoTemplate.save(entity).toDomain();
    }

    /** Busca un cliente por su userId. */
    @Override
    public Optional<Customer> findByUserId(String userId) {
        CustomerEntity entity = mongoTemplate.findById(
                userId, CustomerEntity.class);

        if (entity == null) {
            return Optional.empty();
        }

        return Optional.of(entity.toDomain());
    }
}