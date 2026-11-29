package com.liverpool.customers.adapter.in.rest;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

import com.liverpool.customers.application.port.in.CustomerUseCase;
import com.liverpool.customers.domain.model.Customer;

/** Endpoints de clientes. */
@RestController
@RequestMapping("/api/v1/clientes")
public class CustomerController {

    private final CustomerUseCase customerUseCase;

    /** Recibe el caso de uso de clientes. */
    public CustomerController(CustomerUseCase customerUseCase) {
        this.customerUseCase = customerUseCase;
    }

    /** Crea un cliente con sus pedidos. */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerResponse create(
            @Valid @RequestBody CustomerRequest request) {

        Customer customer = customerUseCase.create(request.toDomain());
        return CustomerResponse.from(customer);
    }

    /** Consulta un cliente. */
    @GetMapping("/{userId}")
    public CustomerResponse getByUserId(@PathVariable String userId) {
        return CustomerResponse.from(customerUseCase.getByUserId(userId));
    }

    /** Actualiza un cliente y sus pedidos. */
    @PutMapping("/{userId}")
    public CustomerResponse update(
            @PathVariable String userId,
            @Valid @RequestBody CustomerUpdateRequest request) {

        Customer customer = customerUseCase.update(request.toDomain(userId));
        return CustomerResponse.from(customer);
    }

    /** Datos de entrada del cliente. */
    public record CustomerRequest(
            @NotBlank String userId,
            @NotBlank String nombre,
            @NotBlank String apellidoPaterno,
            @NotBlank String apellidoMaterno,
            @NotBlank @Email String correo) {

        Customer toDomain() {
            return new Customer(userId, nombre, apellidoPaterno,
                    apellidoMaterno, correo, List.of());
        }
    }

    /** Datos de salida del cliente. */
    public record CustomerResponse(
            String userId,
            String nombre,
            String apellidoPaterno,
            String apellidoMaterno,
            String correo,
            List<String> orders) {

        static CustomerResponse from(Customer customer) {
            return new CustomerResponse(
                    customer.userId(),
                    customer.firstName(),
                    customer.lastName(),
                    customer.secondLastName(),
                    customer.email(),
                    customer.orders());
        }
    }

    /** Datos para actualizar un cliente. */
    public record CustomerUpdateRequest(
            @NotBlank String nombre,
            @NotBlank String apellidoPaterno,
            @NotBlank String apellidoMaterno,
            @NotBlank @Email String correo) {

        Customer toDomain(String userId) {
            return new Customer(userId, nombre, apellidoPaterno,
                    apellidoMaterno, correo, List.of());
        }
    }

    /** Elimina un cliente. */
    @DeleteMapping("/{userId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String userId) {
        customerUseCase.delete(userId);
    }

}
