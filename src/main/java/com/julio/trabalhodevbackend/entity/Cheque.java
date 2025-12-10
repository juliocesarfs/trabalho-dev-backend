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
public class Cheque extends Pagamento {

    @NotBlank(message = "O número do cheque não pode estar vazio")
    @Column(nullable = false, unique = true, length = 20)
    private String numero;

    @Override
    public void processar(PagamentoRequest request) {
        if (request.getNumero() == null || request.getNumero().isBlank()) {
            throw new IllegalArgumentException("Número do cheque é obrigatório para pagamento com cheque");
        }

        this.setValor(request.getValor().doubleValue());
        this.setNumero(request.getNumero());
    }

}
