package com.liverpool.customers;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada de la API de clientes.
 */
@SpringBootApplication
public class CustomersApplication {

    /**
     * Inicia la aplicación de clientes.
     *
     * @param args argumentos de ejecución
     */
    public static void main(String[] args) {
        SpringApplication.run(CustomersApplication.class, args);
    }
}