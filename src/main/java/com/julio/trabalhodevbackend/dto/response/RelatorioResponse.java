package com.julio.trabalhodevbackend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RelatorioResponse {

    private Integer totalPedidos;
    private Double valorTotal;
    private Double ticketMedio;
    private Map<String, Integer> pedidosPorCozinha;
    private List<ItemMaisVendidoResponse> itemsMaisVendidos;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ItemMaisVendidoResponse {
        private String itemNome;
        private Integer quantidadeTotal;
        private Double preco;
    }
}
