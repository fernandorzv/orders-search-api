package com.liverpool.orders;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada de la API de pedidos.
 */
@SpringBootApplication
public class OrdersApplication {

    /**
     * Inicia la aplicación de pedidos.
     *
     * @param args argumentos de ejecución
     */
    public static void main(String[] args) {
        SpringApplication.run(OrdersApplication.class, args);
    }
}