package br.com.yasuhei.pedidos_service.repository;

import br.com.yasuhei.pedidos_service.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
