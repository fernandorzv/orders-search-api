package com.liverpool.customers.domain.model;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

class CustomerTest {

    @Test
    void createCustomer() {
        Customer customer = newCustomer(List.of("583921"));

        assertEquals("82931", customer.userId());
        assertEquals("juan carlos", customer.firstName());
        assertEquals("García", customer.lastName());
        assertEquals("ramirez", customer.secondLastName());
        assertEquals("juan123@gmail.com", customer.email());
        assertEquals(List.of("583921"), customer.orders());
    }

    @Test
    void nullUserId() {
        try {
            new Customer(
                    null,
                    "pedro",
                    "sanchez",
                    "López",
                    "pedro@hotmail.com",
                    List.of());

            fail("Id nulo");
        } catch (IllegalArgumentException e) {
            assertEquals("Id obligatorio", e.getMessage());
        }
    }

    @Test
    void emptyLastName() {
        try {
            new Customer(
                    "7392",
                    "María",
                    " ",
                    "gomez",
                    "maria23@outlook.com",
                    List.of());

            fail("Apellido vacio");
        } catch (IllegalArgumentException e) {
            assertEquals("Campo apellido obligatorio", e.getMessage());
        }
    }

    @Test
    void emptyEmail() {
        try {
            new Customer(
                    "52839",
                    "luis",
                    "Hernández",
                    "perez",
                    "",
                    List.of());

            fail("Email vacio");
        } catch (IllegalArgumentException e) {
            assertEquals("Email obligatorio", e.getMessage());
        }
    }

    @Test
    void nullOrders() {
        try {
            newCustomer(null);

            fail("Lista nula");
        } catch (IllegalArgumentException e) {
            assertEquals(
                    "La lista es nula",
                    e.getMessage());
        }
    }

    @Test
    void emptyOrders() {
        Customer customer = newCustomer(List.of());

        assertTrue(customer.orders().isEmpty());
    }

    @Test
    void ordersListIsCopied() {
        List<String> orders = new ArrayList<>();
        orders.add("92845");

        Customer customer = newCustomer(orders);

        orders.clear();

        assertEquals(List.of("92845"), customer.orders());
    }

    @Test
    void updateOrders() {
        Customer customer = newCustomer(List.of());

        Customer updated = customer.withOrders(
                List.of("83912", "7328"));

        assertTrue(customer.orders().isEmpty());
        assertEquals(
                newCustomer(List.of("83912", "7328")),
                updated);
    }

    private Customer newCustomer(List<String> orders) {
        return new Customer(
                "82931",
                "juan carlos",
                "García",
                "ramirez",
                "juan123@gmail.com",
                orders);
    }
}