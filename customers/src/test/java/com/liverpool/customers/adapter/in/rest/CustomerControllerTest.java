package com.liverpool.customers.adapter.in.rest;

import com.liverpool.customers.application.port.in.CustomerUseCase;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CustomerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CustomerUseCase customerUseCase;

    @Test
    void createReturnsOkWithSuccessMessage() throws Exception {
        mockMvc.perform(post("/api/v1/clientes")
                        .contentType("application/json")
                        .content("""
                                {
                                  "userId": "72834",
                                  "nombre": "Ana",
                                  "apellidoPaterno": "López",
                                  "apellidoMaterno": "Ruiz",
                                  "correo": "ana@example.com"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(content().json("""
                        {
                          "mensaje": "Exitoso"
                        }
                        """, true));

        verify(customerUseCase).create(any());
    }

    @Test
    void openApiDocumentsSuccessResponse() throws Exception {
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paths['/api/v1/clientes'].post.responses['200']")
                        .exists())
                .andExpect(jsonPath("$.components.schemas.CustomerCreatedResponse"
                        + ".properties.mensaje.example").value("Exitoso"));
    }
}
