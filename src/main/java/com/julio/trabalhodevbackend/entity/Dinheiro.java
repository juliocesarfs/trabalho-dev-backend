package com.julio.trabalhodevbackend.entity;

import com.julio.trabalhodevbackend.dto.request.PagamentoRequest;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Dinheiro extends Pagamento {

    @Override
    public void processar(PagamentoRequest request) {
        this.setValor(request.getValor().doubleValue());
    }
}
