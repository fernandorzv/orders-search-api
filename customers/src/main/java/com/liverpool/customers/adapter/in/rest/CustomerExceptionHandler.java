package com.liverpool.customers.adapter.in.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.liverpool.customers.application.exception.ApplicationException;

/** Manejo de errores de Customers. */
@RestControllerAdvice
public class CustomerExceptionHandler {

    /** Cliente no encontrado. */
    @ExceptionHandler(ApplicationException.NotFound.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse notFound(ApplicationException.NotFound e) {
        return new ErrorResponse(404, "CLIENTE_NO_ENCONTRADO", e.getMessage());
    }

    /** Cliente duplicado. */
    @ExceptionHandler(ApplicationException.AlreadyExists.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse alreadyExists(ApplicationException.AlreadyExists e) {
        return new ErrorResponse(409, "CLIENTE_DUPLICADO", e.getMessage());
    }

    /** Servicio externo no disponible. */
    @ExceptionHandler(ApplicationException.ExternalServiceUnavailable.class)
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    public ErrorResponse unavailable(ApplicationException.ExternalServiceUnavailable e) {
        return new ErrorResponse(503, "SERVICIO_NO_DISPONIBLE", e.getMessage());
    }

    /** Datos de entrada incorrectos. */
    @ExceptionHandler({
        MethodArgumentNotValidException.class,
        HttpMessageNotReadableException.class,
        IllegalArgumentException.class
    })
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse badRequest(Exception e) {
        return new ErrorResponse(400, "DATOS_INVALIDOS", "Revisa los datos enviados");
    }

    /** Respuesta de error. */
    public record ErrorResponse(int status, String error, String message) {
    }
}