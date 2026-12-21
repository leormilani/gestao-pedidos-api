package com.leormilani.gestao_pedidos_api.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class PedidoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void deveCriarPedidoComSucesso() throws Exception {
        String json = """
                {
                  "clienteNome": "Maria Silva",
                  "clienteEmail": "maria@exemplo.com",
                  "valorTotal": 149.90
                }
                """;

        mockMvc.perform(post("/api/pedidos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.clienteNome").value("Maria Silva"))
                .andExpect(jsonPath("$.status").value("PENDENTE"));
    }

    @Test
    void deveRetornar400EmFalhaDeValidacao() throws Exception {
        String jsonInvalido = """
                {
                  "clienteNome": "",
                  "clienteEmail": "email-invalido",
                  "valorTotal": 0
                }
                """;

        mockMvc.perform(post("/api/pedidos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonInvalido))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.erro").value("Falha de validação"))
                .andExpect(jsonPath("$.campos").isMap());
    }

    @Test
    void deveRetornar400EmStatusInvalidoNoPatch() throws Exception {
        mockMvc.perform(patch("/api/pedidos/1/status")
                        .param("status", "INVALIDO"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }

    @Test
    void deveRetornar404ParaPedidoInexistente() throws Exception {
        mockMvc.perform(get("/api/pedidos/999999"))
                .andExpect(status().isNotFound());
    }
}