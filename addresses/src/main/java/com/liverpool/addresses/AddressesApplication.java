package com.liverpool.addresses;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada de la API de direcciones.
 */
@SpringBootApplication
public class AddressesApplication {

    /**
     * Inicia la aplicación de direcciones.
     *
     * @param args argumentos de ejecución
     */
    public static void main(String[] args) {
        SpringApplication.run(AddressesApplication.class, args);
    }
}