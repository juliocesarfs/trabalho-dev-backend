package com.julio.trabalhodevbackend.service;

import com.julio.trabalhodevbackend.dto.request.PagamentoRequest;
import com.julio.trabalhodevbackend.entity.Cartao;
import com.julio.trabalhodevbackend.entity.Cheque;
import com.julio.trabalhodevbackend.entity.Dinheiro;
import com.julio.trabalhodevbackend.entity.Pagamento;
import com.julio.trabalhodevbackend.factory.PagamentoFactory;
import com.julio.trabalhodevbackend.repository.CartaoRepository;
import com.julio.trabalhodevbackend.repository.ChequeRepository;
import com.julio.trabalhodevbackend.repository.DinheiroRepository;
import com.julio.trabalhodevbackend.repository.PagamentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PagamentoService {

    private final PagamentoFactory pagamentoFactory;
    private final PagamentoRepository pagamentoRepository;

    public Pagamento criar(PagamentoRequest request) {
        Pagamento pagamento = pagamentoFactory.criar(request.getTipo());
        pagamento.processar(request);
        return pagamentoRepository.save(pagamento);
    }
}
