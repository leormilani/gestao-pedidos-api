package com.leormilani.gestao_pedidos_api.dto;

import com.leormilani.gestao_pedidos_api.model.StatusPedido;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record PedidoRequest(
        @NotBlank(message = "Nome do cliente é obrigatório")
        String clienteNome,

        @Email(message = "E-mail do cliente inválido")
        @NotBlank(message = "E-mail do cliente é obrigatório")
        String clienteEmail,

        @NotNull(message = "Valor total é obrigatório")
        @DecimalMin(value = "0.01", message = "Valor total deve ser maior que zero")
        BigDecimal valorTotal,

        StatusPedido status
) {
}