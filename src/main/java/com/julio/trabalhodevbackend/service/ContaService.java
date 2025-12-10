package com.julio.trabalhodevbackend.service;

import com.julio.trabalhodevbackend.dto.request.CriarContaRequest;
import com.julio.trabalhodevbackend.dto.request.PagamentoRequest;
import com.julio.trabalhodevbackend.dto.response.ContaResponse;
import com.julio.trabalhodevbackend.dto.response.FecharContaResponse;
import com.julio.trabalhodevbackend.entity.Caixa;
import com.julio.trabalhodevbackend.entity.Conta;
import com.julio.trabalhodevbackend.entity.ItemPedido;
import com.julio.trabalhodevbackend.entity.Mesa;
import com.julio.trabalhodevbackend.entity.Pagamento;
import com.julio.trabalhodevbackend.entity.Pedido;
import com.julio.trabalhodevbackend.exception.BusinessRuleException;
import com.julio.trabalhodevbackend.exception.ResourceNotFoundException;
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
                .orElseThrow(() -> new ResourceNotFoundException("Caixa não encontrado"));

        Mesa mesa = mesaRepository.findById(request.getMesaId())
                .orElseThrow(() -> new ResourceNotFoundException("Mesa não encontrada"));

        // Validar se mesa já tem conta aberta
        boolean hasOpenConta = contaRepository.existsByMesaAndPagamentoIsNull(mesa);
        if (hasOpenConta) {
            throw new BusinessRuleException("Mesa já possui uma conta aberta");
        }

        Conta conta = new Conta();
        conta.setNome(request.getNome());
        conta.setCaixa(caixa);
        conta.setMesa(mesa);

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
                .orElseThrow(() -> new ResourceNotFoundException("Conta não encontrada"));

        if (conta.getPagamento() != null) {
            throw new BusinessRuleException("Conta já foi fechada anteriormente");
        }

        if (conta.getPedidos() == null || conta.getPedidos().isEmpty()) {
            throw new BusinessRuleException("Não é possível fechar uma conta sem pedidos");
        }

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

        double valorPago = pagamentoRequest.getValor().doubleValue();
        if (Math.abs(valorPago - valorTotal) > 0.01) {
            throw new BusinessRuleException(
                String.format("Valor do pagamento (R$ %.2f) não corresponde ao total da conta (R$ %.2f)",
                              valorPago, valorTotal)
            );
        }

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
        response.setMesaId(conta.getMesa().getId());
        response.setMesaNumero(conta.getMesa().getNumero());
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
