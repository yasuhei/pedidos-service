package br.com.yasuhei.pedidos_service.controller;

import br.com.yasuhei.pedidos_service.dto.ItemRequest;
import br.com.yasuhei.pedidos_service.model.Pedido;
import br.com.yasuhei.pedidos_service.service.PedidoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping("/pedidos")
    public Pedido criar(@RequestBody List<ItemRequest> itens) {
        return pedidoService.criar(itens);
    }
}
