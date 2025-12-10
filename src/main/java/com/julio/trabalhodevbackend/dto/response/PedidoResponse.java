package com.julio.trabalhodevbackend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PedidoResponse {

    private Long id;
    private Integer numero;
    private LocalDate dataPedido;
    private LocalDate dataEntrega;
    private Long clienteId;
    private String clienteNome;
    private Long cozinhaId;
    private String cozinhaNome;
    private Long contaId;
    private String contaNome;
    private Integer mesaNumero;
    private List<ItemPedidoResponse> itens;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ItemPedidoResponse {
        private Long id;
        private Integer quantidade;
        private Long itemCardapioId;
        private String itemCardapioNome;
        private Double preco;
    }
}
