package com.leormilani.gestao_pedidos_api.dto;

import com.leormilani.gestao_pedidos_api.model.Pedido;
import com.leormilani.gestao_pedidos_api.model.StatusPedido;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PedidoResponse(
        Long id,
        String clienteNome,
        String clienteEmail,
        BigDecimal valorTotal,
        StatusPedido status,
        LocalDateTime criadoEm
) {
    public static PedidoResponse fromEntity(Pedido pedido) {
        return new PedidoResponse(
                pedido.getId(),
                pedido.getClienteNome(),
                pedido.getClienteEmail(),
                pedido.getValorTotal(),
                pedido.getStatus(),
                pedido.getCriadoEm()
        );
    }
}