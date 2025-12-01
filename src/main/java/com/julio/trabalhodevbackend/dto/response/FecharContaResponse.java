package com.julio.trabalhodevbackend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FecharContaResponse {

    private Long id;
    private String nome;
    private Integer quantidadePedidos;
    private Double subtotal;
    private Double taxaServico;
    private Double valorTotal;
    private PagamentoResponse pagamento;
    private LocalDateTime dataFechamento;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PagamentoResponse {
        private String tipo;
        private Double valor;
        private String nroTransacao;
        private String numero;
    }
}
