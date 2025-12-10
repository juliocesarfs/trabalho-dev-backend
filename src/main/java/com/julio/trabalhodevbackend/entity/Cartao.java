package com.julio.trabalhodevbackend.entity;

import com.julio.trabalhodevbackend.dto.request.PagamentoRequest;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Cartao extends Pagamento {

    @NotBlank(message = "O número da transação não pode estar vazio")
    @Column(nullable = false, unique = true, length = 50)
    private String nroTransacao;

    @Override
    public void processar(PagamentoRequest request) {
        if (request.getNroTransacao() == null || request.getNroTransacao().isBlank()) {
            throw new IllegalArgumentException("Número de transação é obrigatório para pagamento com cartão");
        }

        this.setValor(request.getValor().doubleValue());
        this.setNroTransacao(request.getNroTransacao());
    }
}
