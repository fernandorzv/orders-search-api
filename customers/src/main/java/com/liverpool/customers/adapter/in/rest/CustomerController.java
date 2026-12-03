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

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

/** Endpoints de clientes. */
@RestController
@RequestMapping("/api/v1/clientes")
@Tag(name = "Clientes", description = "Administración de clientes y sus pedidos.")
public class CustomerController {

    private final CustomerUseCase customerUseCase;

    /** Recibe el caso de uso de clientes. */
    public CustomerController(CustomerUseCase customerUseCase) {
        this.customerUseCase = customerUseCase;
    }

    /** Crea un cliente con sus pedidos. */
    @Operation(summary = "Crear cliente",
            description = "Registra un cliente y llena sus pedidos desde el servicio externo.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Exitoso",
                    content = @Content(schema = @Schema(implementation = CustomerCreatedResponse.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos."),
            @ApiResponse(responseCode = "409", description = "El cliente ya existe."),
            @ApiResponse(responseCode = "503", description = "Servicio externo no disponible.")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    public CustomerCreatedResponse create(
            @Valid @RequestBody CustomerRequest request) {

        customerUseCase.create(request.toDomain());
        return new CustomerCreatedResponse("Exitoso");
    }

    /** Consulta un cliente. */
    @Operation(summary = "Consultar cliente",
            description = "Obtiene un cliente por su identificador.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cliente encontrado.",
                    content = @Content(schema = @Schema(implementation = CustomerResponse.class))),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado.")
    })
    @GetMapping("/{userId}")
    public CustomerResponse getByUserId(
            @Parameter(description = "Identificador del cliente.",
                    example = "75c97531-abf5-4524-8107-90aa48d08efc")
            @PathVariable String userId) {
        return CustomerResponse.from(customerUseCase.getByUserId(userId));
    }

    /** Actualiza un cliente y sus pedidos. */
    @Operation(summary = "Actualizar cliente",
            description = "Actualiza los datos de un cliente y refresca sus pedidos.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cliente actualizado.",
                    content = @Content(schema = @Schema(implementation = CustomerResponse.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos."),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado."),
            @ApiResponse(responseCode = "503", description = "Servicio externo no disponible.")
    })
    @PutMapping("/{userId}")
    public CustomerResponse update(
            @Parameter(description = "Identificador del cliente.",
                    example = "75c97531-abf5-4524-8107-90aa48d08efc")
            @PathVariable String userId,
            @Valid @RequestBody CustomerUpdateRequest request) {

        Customer customer = customerUseCase.update(request.toDomain(userId));
        return CustomerResponse.from(customer);
    }

    /** Elimina un cliente. */
    @Operation(summary = "Eliminar cliente",
            description = "Elimina un cliente por su identificador.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Cliente eliminado."),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado.")
    })
    @DeleteMapping("/{userId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @Parameter(description = "Identificador del cliente.",
                    example = "75c97531-abf5-4524-8107-90aa48d08efc")
            @PathVariable String userId) {
        customerUseCase.delete(userId);
    }

    /** Datos de entrada del cliente. */
    @Schema(description = "Datos necesarios para registrar un cliente.")
    public record CustomerRequest(
            @Schema(description = "Identificador único del cliente.",
                    example = "75c97531-abf5-4524-8107-90aa48d08efc")
            @NotBlank String userId,
            @Schema(description = "Nombre del cliente.", example = "Ana")
            @NotBlank String nombre,
            @Schema(description = "Apellido paterno.", example = "López")
            @NotBlank String apellidoPaterno,
            @Schema(description = "Apellido materno.", example = "Ruiz")
            @NotBlank String apellidoMaterno,
            @Schema(description = "Correo electrónico.", example = "ana@example.com")
            @NotBlank @Email String correo) {

        Customer toDomain() {
            return new Customer(userId, nombre, apellidoPaterno,
                    apellidoMaterno, correo, List.of());
        }
    }

    /** Confirmación de creación de un cliente. */
    @Schema(description = "Mensaje de confirmación al crear un cliente.")
    public record CustomerCreatedResponse(
            @Schema(description = "Resultado de la operación.", example = "Exitoso")
            String mensaje) {
    }

    /** Datos de salida del cliente. */
    @Schema(description = "Información de un cliente y sus pedidos.")
    public record CustomerResponse(
            @Schema(description = "Identificador único del cliente.",
                    example = "75c97531-abf5-4524-8107-90aa48d08efc")
            String userId,
            @Schema(description = "Nombre del cliente.", example = "Ana")
            String nombre,
            @Schema(description = "Apellido paterno.", example = "López")
            String apellidoPaterno,
            @Schema(description = "Apellido materno.", example = "Ruiz")
            String apellidoMaterno,
            @Schema(description = "Correo electrónico.", example = "ana@example.com")
            String correo,
            @Schema(description = "Referencias de los pedidos asociados.",
                    example = "[\"3010091676\", \"30100916760987\", \"632005897\"]")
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
    @Schema(description = "Datos para actualizar la información de un cliente.")
    public record CustomerUpdateRequest(
            @Schema(description = "Nombre del cliente.", example = "Ana")
            @NotBlank String nombre,
            @Schema(description = "Apellido paterno.", example = "López")
            @NotBlank String apellidoPaterno,
            @Schema(description = "Apellido materno.", example = "Ruiz")
            @NotBlank String apellidoMaterno,
            @Schema(description = "Correo electrónico.", example = "ana@example.com")
            @NotBlank @Email String correo) {

        Customer toDomain(String userId) {
            return new Customer(userId, nombre, apellidoPaterno,
                    apellidoMaterno, correo, List.of());
        }
    }

}
