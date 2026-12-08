package br.com.yasuhei.pedidos_service.service;

import br.com.yasuhei.pedidos_service.adapter.out.EstoqueClient;
import br.com.yasuhei.pedidos_service.dto.ItemRequest;
import br.com.yasuhei.pedidos_service.dto.ProdutoResponse;
import br.com.yasuhei.pedidos_service.model.Pedido;
import br.com.yasuhei.pedidos_service.repository.PedidoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final EstoqueClient estoqueClient;

    public PedidoService(PedidoRepository pedidoRepository, EstoqueClient estoqueClient) {
        this.pedidoRepository = pedidoRepository;
        this.estoqueClient = estoqueClient;
    }

    @Transactional
    public Pedido criar(List<ItemRequest> itens) {
        Pedido pedido = new Pedido();

        for (ItemRequest item: itens) {
            ProdutoResponse produto = estoqueClient.comprar(item.produtoId(), item.quantidade());
            pedido.adicionarItem(produto.id(), item.quantidade(), produto.preco());
        }
        return pedidoRepository.save(pedido);
    }

}
