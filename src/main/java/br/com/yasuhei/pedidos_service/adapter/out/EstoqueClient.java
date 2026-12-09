package br.com.yasuhei.pedidos_service.adapter.out;

import br.com.yasuhei.pedidos_service.dto.CompraRequest;
import br.com.yasuhei.pedidos_service.dto.ProdutoResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class EstoqueClient {

    private final RestClient restClient;

    public EstoqueClient(@Value("${estoque.url}") String baseUrl) {
        this.restClient = RestClient.builder().baseUrl(baseUrl).build();
    }

    public ProdutoResponse comprar(Long produtoId, int quantidade) {
        return restClient.post()
                .uri("/produtos/{id}/comprar", produtoId)
                .body(new CompraRequest(quantidade))
                .retrieve()
                .body(ProdutoResponse.class);
    }

    public void repor(Long produtoId, int quantidade) {
        restClient.post().uri("/produtos/{id}/repor", produtoId)
                .body(new CompraRequest(quantidade))
                .retrieve()
                .toBodilessEntity();
    }
}