package com.leormilani.gestao_pedidos_api.service;

import com.leormilani.gestao_pedidos_api.dto.PedidoRequest;
import com.leormilani.gestao_pedidos_api.dto.PedidoResponse;
import com.leormilani.gestao_pedidos_api.model.Pedido;
import com.leormilani.gestao_pedidos_api.model.StatusPedido;
import com.leormilani.gestao_pedidos_api.repository.PedidoRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PedidoService {

    private final PedidoRepository repository;

    public PedidoService(PedidoRepository repository) {
        this.repository = repository;
    }

    public PedidoResponse criar(PedidoRequest request) {
        Pedido pedido = new Pedido();
        pedido.setClienteNome(request.clienteNome());
        pedido.setClienteEmail(request.clienteEmail());
        pedido.setValorTotal(request.valorTotal());
        pedido.setStatus(request.status());

        Pedido salvo = repository.save(pedido);
        return PedidoResponse.fromEntity(salvo);
    }

    @Transactional(readOnly = true)
    public List<PedidoResponse> listar(StatusPedido status) {
        List<Pedido> pedidos = (status != null)
                ? repository.findByStatus(status)
                : repository.findAll();
        return pedidos.stream().map(PedidoResponse::fromEntity).toList();
    }

    @Transactional(readOnly = true)
    public Optional<PedidoResponse> buscarPorId(Long id) {
        return repository.findById(id).map(PedidoResponse::fromEntity);
    }

    public Optional<PedidoResponse> atualizar(Long id, PedidoRequest request) {
        return repository.findById(id).map(pedido -> {
            pedido.setClienteNome(request.clienteNome());
            pedido.setClienteEmail(request.clienteEmail());
            pedido.setValorTotal(request.valorTotal());
            if (request.status() != null) {
                pedido.setStatus(request.status());
            }
            return PedidoResponse.fromEntity(repository.save(pedido));
        });
    }

    public Optional<PedidoResponse> atualizarStatus(Long id, StatusPedido status) {
        return repository.findById(id).map(pedido -> {
            pedido.setStatus(status);
            return PedidoResponse.fromEntity(repository.save(pedido));
        });
    }

    public boolean remover(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }
}