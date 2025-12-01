package com.julio.trabalhodevbackend.service;

import com.julio.trabalhodevbackend.dto.request.PagamentoRequest;
import com.julio.trabalhodevbackend.entity.Cartao;
import com.julio.trabalhodevbackend.entity.Cheque;
import com.julio.trabalhodevbackend.entity.Dinheiro;
import com.julio.trabalhodevbackend.entity.Pagamento;
import com.julio.trabalhodevbackend.repository.CartaoRepository;
import com.julio.trabalhodevbackend.repository.ChequeRepository;
import com.julio.trabalhodevbackend.repository.DinheiroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PagamentoService {

    private final DinheiroRepository dinheiroRepository;
    private final CartaoRepository cartaoRepository;
    private final ChequeRepository chequeRepository;

    public Pagamento criar(PagamentoRequest request) {
        String tipo = request.getTipo().toUpperCase();
        double valor = request.getValor().doubleValue();

        switch (tipo) {
            case "DINHEIRO":
                Dinheiro dinheiro = new Dinheiro();
                dinheiro.setValor(valor);
                return dinheiroRepository.save(dinheiro);

            case "CARTAO":
                if (request.getNroTransacao() == null || request.getNroTransacao().isBlank()) {
                    throw new IllegalArgumentException("Número de transação é obrigatório para pagamento com cartão");
                }
                Cartao cartao = new Cartao();
                cartao.setValor(valor);
                cartao.setNroTransacao(request.getNroTransacao());
                return cartaoRepository.save(cartao);

            case "CHEQUE":
                if (request.getNumero() == null || request.getNumero().isBlank()) {
                    throw new IllegalArgumentException("Número do cheque é obrigatório para pagamento com cheque");
                }
                Cheque cheque = new Cheque();
                cheque.setValor(valor);
                cheque.setNumero(request.getNumero());
                return chequeRepository.save(cheque);

            default:
                throw new IllegalArgumentException("Tipo de pagamento inválido: " + tipo);
        }
    }
}
