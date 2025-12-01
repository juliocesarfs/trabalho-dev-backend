package com.julio.trabalhodevbackend.service;

import com.julio.trabalhodevbackend.dto.request.CriarContaRequest;
import com.julio.trabalhodevbackend.dto.request.PagamentoRequest;
import com.julio.trabalhodevbackend.dto.response.ContaResponse;
import com.julio.trabalhodevbackend.dto.response.FecharContaResponse;
import com.julio.trabalhodevbackend.entity.Caixa;
import com.julio.trabalhodevbackend.entity.Conta;
import com.julio.trabalhodevbackend.entity.ItemPedido;
import com.julio.trabalhodevbackend.entity.Pagamento;
import com.julio.trabalhodevbackend.entity.Pedido;
import com.julio.trabalhodevbackend.repository.CaixaRepository;
import com.julio.trabalhodevbackend.repository.ContaRepository;
import com.julio.trabalhodevbackend.repository.MesaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ContaService {

    private final ContaRepository contaRepository;
    private final CaixaRepository caixaRepository;
    private final MesaRepository mesaRepository;
    private final PagamentoService pagamentoService;

    public ContaResponse criar(CriarContaRequest request) {
        Caixa caixa = caixaRepository.findById(request.getCaixaId())
                .orElseThrow(() -> new IllegalArgumentException("Caixa não encontrado"));

        mesaRepository.findById(request.getMesaId())
                .orElseThrow(() -> new IllegalArgumentException("Mesa não encontrada"));

        Conta conta = new Conta();
        conta.setNome(request.getNome());
        conta.setCaixa(caixa);

        Conta saved = contaRepository.save(conta);
        return convertToResponse(saved);
    }

    public List<ContaResponse> listar() {
        return contaRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public FecharContaResponse fecharConta(Long contaId, PagamentoRequest pagamentoRequest) {
        Conta conta = contaRepository.findById(contaId)
                .orElseThrow(() -> new IllegalArgumentException("Conta não encontrada"));

        double subtotal = 0.0;
        int quantidadePedidos = 0;

        for (Pedido pedido : conta.getPedidos()) {
            quantidadePedidos++;
            for (ItemPedido item : pedido.getItens()) {
                subtotal += item.getItemCardapio().getPreco() * item.getQuantidade();
            }
        }

        double taxaServico = subtotal * 0.10;
        double valorTotal = subtotal + taxaServico;

        Pagamento pagamento = pagamentoService.criar(pagamentoRequest);
        conta.setPagamento(pagamento);

        Conta contaFechada = contaRepository.save(conta);

        return convertToFecharContaResponse(contaFechada, subtotal, taxaServico, valorTotal);
    }

    private ContaResponse convertToResponse(Conta conta) {
        ContaResponse response = new ContaResponse();
        response.setId(conta.getId());
        response.setNome(conta.getNome());
        response.setCaixaId(conta.getCaixa().getId());
        response.setCaixaNome(conta.getCaixa().getNome());
        response.setQuantidadePedidos(conta.getPedidos().size());
        response.setTemPagamento(conta.getPagamento() != null);
        return response;
    }

    private FecharContaResponse convertToFecharContaResponse(Conta conta, double subtotal, double taxaServico, double valorTotal) {
        FecharContaResponse response = new FecharContaResponse();
        response.setId(conta.getId());
        response.setNome(conta.getNome());
        response.setQuantidadePedidos(conta.getPedidos().size());
        response.setSubtotal(subtotal);
        response.setTaxaServico(taxaServico);
        response.setValorTotal(valorTotal);
        response.setDataFechamento(LocalDateTime.now());

        if (conta.getPagamento() != null) {
            FecharContaResponse.PagamentoResponse pagamento = new FecharContaResponse.PagamentoResponse();
            pagamento.setValor(conta.getPagamento().getValor());
            pagamento.setTipo(conta.getPagamento().getClass().getSimpleName());

            if (conta.getPagamento().getClass().getSimpleName().equals("Cartao")) {
                pagamento.setNroTransacao(((com.julio.trabalhodevbackend.entity.Cartao) conta.getPagamento()).getNroTransacao());
            } else if (conta.getPagamento().getClass().getSimpleName().equals("Cheque")) {
                pagamento.setNumero(((com.julio.trabalhodevbackend.entity.Cheque) conta.getPagamento()).getNumero());
            }

            response.setPagamento(pagamento);
        }

        return response;
    }
}
