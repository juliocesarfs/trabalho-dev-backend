package com.julio.trabalhodevbackend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContaResponse {

    private Long id;
    private String nome;
    private Long caixaId;
    private String caixaNome;
    private Integer quantidadePedidos;
    private Boolean temPagamento;
}
