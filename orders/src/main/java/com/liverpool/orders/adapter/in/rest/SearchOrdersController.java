package com.liverpool.orders.adapter.in.rest;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

import com.liverpool.orders.application.port.in.SearchOrdersUseCase;
import com.liverpool.orders.application.port.in.SearchOrdersUseCase.SearchResult;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import io.swagger.v3.oas.annotations.responses.ApiResponses;

/** Endpoints de busqueda de pedidos. */
@RestController
@RequestMapping("/api/v1/pedidos")
@Tag(name = "Pedidos", description = "Búsqueda flexible de pedidos y productos.")
public class SearchOrdersController {

    private final SearchOrdersUseCase searchOrdersUseCase;

    /** Recibe el servicio de busqueda. */
    public SearchOrdersController(SearchOrdersUseCase searchOrdersUseCase) {
        this.searchOrdersUseCase = searchOrdersUseCase;
    }

    /** Busca pedidos por texto. */
    @GetMapping("/busqueda")
    @Operation(summary = "Buscar pedidos", description = "Busca pedidos mediante referencias o nombres de productos.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Resultados de búsqueda.", content = @Content(array = @ArraySchema(schema = @Schema(implementation = SearchResult.class)))),
            @ApiResponse(responseCode = "503", description = "Servicio externo no disponible.")
    })
    public List<SearchResult> search(
            @Parameter(description = "Texto para buscar pedidos o productos.", example = "levis") @RequestParam(name = "q", defaultValue = "") String query) {

        try {
            return searchOrdersUseCase.search(query);
        } catch (RestClientException e) {
            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Servicio externo no disponible", e);
        }
    }
}