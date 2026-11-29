package com.liverpool.customers.application.exception;

/**
 * Excepciones de la aplicación.
 */
public final class ApplicationException {

    private ApplicationException() {
    }

    /** Recurso no encontrado. */
    public static final class NotFound extends RuntimeException {

        /** Recibe el mensaje. */
        public NotFound(String message) {
            super(message);
        }
    }

    /** Recurso duplicado. */
    public static final class AlreadyExists extends RuntimeException {

        /** Recibe el mensaje. */
        public AlreadyExists(String message) {
            super(message);
        }
    }

    /** Servicio externo no disponible. */
    public static final class ExternalServiceUnavailable extends RuntimeException {

        /** Recibe el mensaje y la causa. */
        public ExternalServiceUnavailable(String message, Throwable cause) {
            super(message, cause);
        }
    }
}