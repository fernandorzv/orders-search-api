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

/** Endpoints de busqueda de pedidos. */
@RestController
@RequestMapping("/api/v1/pedidos")
public class SearchOrdersController {

    private final SearchOrdersUseCase searchOrdersUseCase;

    /** Recibe el servicio de busqueda. */
    public SearchOrdersController(SearchOrdersUseCase searchOrdersUseCase) {
        this.searchOrdersUseCase = searchOrdersUseCase;
    }

    /** Busca pedidos por texto. */
    @GetMapping("/busqueda")
    public List<SearchResult> search(
            @RequestParam(name = "q", defaultValue = "") String query) {

        try {
            return searchOrdersUseCase.search(query);
        } catch (RestClientException e) {
            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Servicio externo no disponible", e);
        }
    }
}