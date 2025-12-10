package com.julio.trabalhodevbackend.factory;

import com.julio.trabalhodevbackend.entity.*;
import org.springframework.stereotype.Component;

@Component
public class PagamentoFactory {

    public Pagamento criar(String tipo) {
        return switch (tipo.toUpperCase()) {
            case "DINHEIRO" -> new Dinheiro();
            case "CARTAO" -> new Cartao();
            case "CHEQUE" -> new Cheque();
            default -> throw new IllegalArgumentException("Tipo de pagamento inválido: " + tipo);
        };
    }
}
