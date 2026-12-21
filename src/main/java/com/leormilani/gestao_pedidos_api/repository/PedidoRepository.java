package com.leormilani.gestao_pedidos_api.repository;

import com.leormilani.gestao_pedidos_api.model.Pedido;
import com.leormilani.gestao_pedidos_api.model.StatusPedido;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findByStatus(StatusPedido status);
}