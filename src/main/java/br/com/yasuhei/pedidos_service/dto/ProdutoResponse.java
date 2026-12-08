package br.com.yasuhei.pedidos_service.dto;

public record ProdutoResponse(Long id, String nome, double preco, int quantidadeEmEstoque) {
}
