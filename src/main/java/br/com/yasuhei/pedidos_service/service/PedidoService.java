package br.com.yasuhei.pedidos_service.service;

import br.com.yasuhei.pedidos_service.adapter.out.EstoqueClient;
import br.com.yasuhei.pedidos_service.dto.ItemRequest;
import br.com.yasuhei.pedidos_service.dto.ProdutoResponse;
import br.com.yasuhei.pedidos_service.model.Pedido;
import br.com.yasuhei.pedidos_service.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final EstoqueClient estoqueClient;

    public PedidoService(PedidoRepository pedidoRepository, EstoqueClient estoqueClient) {
        this.pedidoRepository = pedidoRepository;
        this.estoqueClient = estoqueClient;
    }

     public Pedido criar(List<ItemRequest> itens) {
        Pedido pedido = new Pedido();
        List<ItemRequest> baixados = new ArrayList<>();

        try {
            for (ItemRequest item : itens) {
                ProdutoResponse produto = estoqueClient.comprar(item.produtoId(), item.quantidade());
                baixados.add(item);
                pedido.adicionarItem(produto.id(), item.quantidade(), produto.preco());
            }
            return pedidoRepository.save(pedido);
        } catch (RuntimeException e) {
            for (ItemRequest item : baixados) {
                try {
                    estoqueClient.repor(item.produtoId(), item.quantidade());
                } catch (RuntimeException erroDeCompensacao) {
                    System.err.println("Falha ao repor produto " + item.produtoId());
                }
            }
            throw e;
        }
    }

}
