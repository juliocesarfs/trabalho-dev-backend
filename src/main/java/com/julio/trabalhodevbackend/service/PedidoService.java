package com.julio.trabalhodevbackend.service;

import com.julio.trabalhodevbackend.dto.request.CriarPedidoRequest;
import com.julio.trabalhodevbackend.dto.response.PedidoResponse;
import com.julio.trabalhodevbackend.dto.response.RelatorioResponse;
import com.julio.trabalhodevbackend.entity.Cliente;
import com.julio.trabalhodevbackend.entity.Conta;
import com.julio.trabalhodevbackend.entity.Cozinha;
import com.julio.trabalhodevbackend.entity.ItemCardapio;
import com.julio.trabalhodevbackend.entity.ItemPedido;
import com.julio.trabalhodevbackend.entity.Pedido;
import com.julio.trabalhodevbackend.exception.BusinessRuleException;
import com.julio.trabalhodevbackend.exception.ResourceNotFoundException;
import com.julio.trabalhodevbackend.repository.ClienteRepository;
import com.julio.trabalhodevbackend.repository.ContaRepository;
import com.julio.trabalhodevbackend.repository.CozinhaRepository;
import com.julio.trabalhodevbackend.repository.ItemCardapioRepository;
import com.julio.trabalhodevbackend.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final CozinhaRepository cozinhaRepository;
    private final ItemCardapioRepository itemCardapioRepository;
    private final ContaRepository contaRepository;

    public PedidoResponse criar(CriarPedidoRequest request) {
        Conta conta = contaRepository.findById(request.getContaId())
                .orElseThrow(() -> new ResourceNotFoundException("Conta não encontrada"));

        if (conta.getPagamento() != null) {
            throw new BusinessRuleException("Não é possível adicionar pedidos a uma conta já fechada");
        }

        Cliente cliente = clienteRepository.findById(request.getClienteId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado"));

        Cozinha cozinha = cozinhaRepository.findById(request.getCozinhaId())
                .orElseThrow(() -> new ResourceNotFoundException("Cozinha não encontrada"));

        Pedido pedido = new Pedido();
        pedido.setNumero(gerarNumeroPedido());
        pedido.setDataPedido(LocalDate.now());
        pedido.setCliente(cliente);
        pedido.setCozinha(cozinha);
        pedido.setConta(conta);

        for (CriarPedidoRequest.ItemPedidoRequest itemRequest : request.getItens()) {
            ItemCardapio itemCardapio = itemCardapioRepository.findById(itemRequest.getItemCardapioId())
                    .orElseThrow(() -> new ResourceNotFoundException("Item de cardápio não encontrado"));

            ItemPedido itemPedido = new ItemPedido();
            itemPedido.setQuantidade(itemRequest.getQuantidade());
            itemPedido.setItemCardapio(itemCardapio);
            pedido.getItens().add(itemPedido);
        }

        Pedido saved = pedidoRepository.save(pedido);
        return convertToResponse(saved);
    }

    public List<PedidoResponse> listar() {
        return pedidoRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public RelatorioResponse relatorioPerioudo(LocalDate dataInicio, LocalDate dataFim) {
        List<Pedido> pedidos = pedidoRepository.findByDataPedidoBetween(dataInicio, dataFim);

        if (pedidos.isEmpty()) {
            return new RelatorioResponse(0, 0.0, 0.0, new HashMap<>(), new ArrayList<>());
        }

        int totalPedidos = pedidos.size();
        double valorTotal = 0.0;
        Map<String, Integer> pedidosPorCozinha = new HashMap<>();
        Map<String, RelatorioResponse.ItemMaisVendidoResponse> itemsVendidos = new HashMap<>();

        for (Pedido pedido : pedidos) {
            String cozinhaNome = pedido.getCozinha().getNome();
            pedidosPorCozinha.put(cozinhaNome, pedidosPorCozinha.getOrDefault(cozinhaNome, 0) + 1);

            for (ItemPedido item : pedido.getItens()) {
                double preco = item.getItemCardapio().getPreco();
                int quantidade = item.getQuantidade();
                valorTotal += preco * quantidade;

                String itemNome = item.getItemCardapio().getNome();
                itemsVendidos.putIfAbsent(itemNome,
                        new RelatorioResponse.ItemMaisVendidoResponse(itemNome, 0, preco));

                RelatorioResponse.ItemMaisVendidoResponse itemResponse = itemsVendidos.get(itemNome);
                itemResponse.setQuantidadeTotal(itemResponse.getQuantidadeTotal() + quantidade);
            }
        }

        double ticketMedio = totalPedidos > 0 ? valorTotal / totalPedidos : 0.0;

        List<RelatorioResponse.ItemMaisVendidoResponse> itemsMaisVendidos = itemsVendidos.values().stream()
                .sorted((a, b) -> Integer.compare(b.getQuantidadeTotal(), a.getQuantidadeTotal()))
                .limit(10)
                .collect(Collectors.toList());

        return new RelatorioResponse(totalPedidos, valorTotal, ticketMedio, pedidosPorCozinha, itemsMaisVendidos);
    }

    private Integer gerarNumeroPedido() {
        long count = pedidoRepository.count();
        return (int) (count + 1);
    }

    private PedidoResponse convertToResponse(Pedido pedido) {
        PedidoResponse response = new PedidoResponse();
        response.setId(pedido.getId());
        response.setNumero(pedido.getNumero());
        response.setDataPedido(pedido.getDataPedido());
        response.setDataEntrega(pedido.getDataEntrega());
        response.setClienteId(pedido.getCliente().getId());
        response.setClienteNome(pedido.getCliente().getNome());
        response.setCozinhaId(pedido.getCozinha().getId());
        response.setCozinhaNome(pedido.getCozinha().getNome());
        response.setContaId(pedido.getConta().getId());
        response.setContaNome(pedido.getConta().getNome());
        response.setMesaNumero(pedido.getConta().getMesa().getNumero());

        List<PedidoResponse.ItemPedidoResponse> itensResponse = pedido.getItens().stream()
                .map(item -> new PedidoResponse.ItemPedidoResponse(
                        item.getId(),
                        item.getQuantidade(),
                        item.getItemCardapio().getId(),
                        item.getItemCardapio().getNome(),
                        item.getItemCardapio().getPreco()
                ))
                .collect(Collectors.toList());

        response.setItens(itensResponse);
        return response;
    }
}
