package com.julio.trabalhodevbackend.config;

import com.julio.trabalhodevbackend.entity.*;
import com.julio.trabalhodevbackend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private CaixaRepository caixaRepository;
    @Autowired
    private CozinhaRepository cozinhaRepository;
    @Autowired
    private GarcomRepository garcomRepository;
    @Autowired
    private GerenteRepository gerenteRepository;
    @Autowired
    private ClienteRepository clienteRepository;
    @Autowired
    private RestauranteRepository restauranteRepository;
    @Autowired
    private MesaRepository mesaRepository;
    @Autowired
    private CategoriaRepository categoriaRepository;
    @Autowired
    private ItemCardapioRepository itemCardapioRepository;
    @Autowired
    private CardapioRepository cardapioRepository;
    @Autowired
    private PedidoRepository pedidoRepository;
    @Autowired
    private PagamentoRepository pagamentoRepository;
    @Autowired
    private ContaRepository contaRepository;
    @Autowired
    private DinheiroRepository dinheiroRepository;
    @Autowired
    private CartaoRepository cartaoRepository;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        try {
            if (categoriaRepository.count() == 0) {
                System.out.println("=== INICIANDO POPULAÇÃO DO BANCO DE DADOS ===");

                criarUsuarios();
                System.out.println("✓ Usuários criados");

                criarClientes();
                System.out.println("✓ Clientes criados");

                criarRestaurante();
                System.out.println("✓ Restaurante criado");

                criarMesas();
                System.out.println("✓ Mesas criadas");

                criarCategorias();
                System.out.println("✓ Categorias criadas");

                criarItensCardapio();
                System.out.println("✓ Itens de Cardápio criados");

                criarCardapio();
                System.out.println("✓ Cardápio criado");

                criarPedidos();
                System.out.println("✓ Pedidos criados");

                criarPagamentos();
                System.out.println("✓ Pagamentos criados");

                criarContas();
                System.out.println("✓ Contas criadas");

                System.out.println("=== POPULAÇÃO CONCLUÍDA COM SUCESSO ===");
            } else {
                System.out.println("Base de dados já populada. Pulando inicialização.");
            }
        } catch (Exception e) {
            System.err.println("ERRO ao popular banco de dados:");
            e.printStackTrace();
            throw e;
        }
    }

    private void criarUsuarios() {
        Caixa caixa1 = new Caixa();
        caixa1.setNome("João Caixa");
        caixa1.setLogin("caixa1");
        caixa1.setSenha("senha123");
        caixaRepository.save(caixa1);

        Caixa caixa2 = new Caixa();
        caixa2.setNome("Maria Caixa");
        caixa2.setLogin("caixa2");
        caixa2.setSenha("senha123");
        caixaRepository.save(caixa2);

        Cozinha cozinha1 = new Cozinha();
        cozinha1.setNome("Pedro Cozinha");
        cozinha1.setLogin("cozinha1");
        cozinha1.setSenha("senha123");
        cozinhaRepository.save(cozinha1);

        Cozinha cozinha2 = new Cozinha();
        cozinha2.setNome("Ana Cozinha");
        cozinha2.setLogin("cozinha2");
        cozinha2.setSenha("senha123");
        cozinhaRepository.save(cozinha2);

        Garcom garcom1 = new Garcom();
        garcom1.setNome("Carlos Garcom");
        garcom1.setLogin("garcom1");
        garcom1.setSenha("senha123");
        garcom1.setMesas(new HashSet<>());
        garcomRepository.save(garcom1);

        Garcom garcom2 = new Garcom();
        garcom2.setNome("Lucia Garcom");
        garcom2.setLogin("garcom2");
        garcom2.setSenha("senha123");
        garcom2.setMesas(new HashSet<>());
        garcomRepository.save(garcom2);

        Garcom garcom3 = new Garcom();
        garcom3.setNome("Felipe Garcom");
        garcom3.setLogin("garcom3");
        garcom3.setSenha("senha123");
        garcom3.setMesas(new HashSet<>());
        garcomRepository.save(garcom3);

        Gerente gerente = new Gerente();
        gerente.setNome("Roberto Gerente");
        gerente.setLogin("gerente1");
        gerente.setSenha("senha123");
        gerenteRepository.save(gerente);
    }

    private void criarClientes() {
        Cliente cliente1 = new Cliente();
        cliente1.setNome("João Silva");
        cliente1.setHoraChegada(LocalTime.of(12, 0));
        cliente1.setHoraSaida(LocalTime.of(13, 30));
        clienteRepository.save(cliente1);

        Cliente cliente2 = new Cliente();
        cliente2.setNome("Maria Santos");
        cliente2.setHoraChegada(LocalTime.of(12, 15));
        cliente2.setHoraSaida(LocalTime.of(14, 0));
        clienteRepository.save(cliente2);

        Cliente cliente3 = new Cliente();
        cliente3.setNome("Pedro Costa");
        cliente3.setHoraChegada(LocalTime.of(12, 30));
        cliente3.setHoraSaida(LocalTime.of(13, 45));
        clienteRepository.save(cliente3);

        Cliente cliente4 = new Cliente();
        cliente4.setNome("Ana Paula");
        cliente4.setHoraChegada(LocalTime.of(13, 0));
        cliente4.setHoraSaida(LocalTime.of(14, 30));
        clienteRepository.save(cliente4);

        Cliente cliente5 = new Cliente();
        cliente5.setNome("Carlos Mendes");
        cliente5.setHoraChegada(LocalTime.of(13, 15));
        cliente5.setHoraSaida(LocalTime.of(15, 0));
        clienteRepository.save(cliente5);
    }

    private void criarRestaurante() {
        Restaurante restaurante = new Restaurante();
        restaurante.setMesas(new HashSet<>());
        restaurante.setGarcons(new HashSet<>());

        List<Garcom> garcons = garcomRepository.findAll();
        restaurante.getGarcons().addAll(garcons);

        restauranteRepository.save(restaurante);
    }

    private void criarMesas() {
        List<Garcom> garcons = garcomRepository.findAll();
        Restaurante restaurante = restauranteRepository.findAll().get(0);

        for (int i = 1; i <= 5; i++) {
            Mesa mesa = new Mesa();
            mesa.setNumero(i);
            mesa.setDisponivel(true);
            mesa.setGarcons(new HashSet<>());
            mesa.setContas(new HashSet<>());

            if (i == 1) {
                mesa.getGarcons().add(garcons.get(0));
                mesa.getGarcons().add(garcons.get(1));
            } else if (i == 2) {
                mesa.getGarcons().add(garcons.get(1));
            } else if (i == 3) {
                mesa.getGarcons().add(garcons.get(2));
            } else if (i == 4) {
                mesa.getGarcons().add(garcons.get(0));
            } else if (i == 5) {
                mesa.getGarcons().add(garcons.get(0));
                mesa.getGarcons().add(garcons.get(2));
            }

            mesaRepository.save(mesa);
            restaurante.getMesas().add(mesa);
        }

        restauranteRepository.save(restaurante);
    }

    private void criarCategorias() {
        Categoria bebidas = new Categoria();
        bebidas.setNome("Bebidas");
        categoriaRepository.save(bebidas);

        Categoria pratos = new Categoria();
        pratos.setNome("Pratos Principais");
        categoriaRepository.save(pratos);

        Categoria sobremesas = new Categoria();
        sobremesas.setNome("Sobremesas");
        categoriaRepository.save(sobremesas);
    }

    private void criarItensCardapio() {
        List<Categoria> categorias = categoriaRepository.findAll();
        if (categorias.size() < 3) {
            throw new RuntimeException("Categorias não foram criadas corretamente");
        }

        Categoria bebidas = categorias.get(0);
        Categoria pratos = categorias.get(1);
        Categoria sobremesas = categorias.get(2);

        ItemCardapio item1 = new ItemCardapio();
        item1.setNome("Refrigerante");
        item1.setPreco(5.0);
        item1.setCategoria(bebidas);
        item1.setDisponivelNaCozinha(true);
        itemCardapioRepository.save(item1);

        ItemCardapio item2 = new ItemCardapio();
        item2.setNome("Chopp 300ml");
        item2.setPreco(8.0);
        item2.setCategoria(bebidas);
        item2.setDisponivelNaCozinha(true);
        itemCardapioRepository.save(item2);

        ItemCardapio item3 = new ItemCardapio();
        item3.setNome("Vinho Tinto");
        item3.setPreco(25.0);
        item3.setCategoria(bebidas);
        item3.setDisponivelNaCozinha(true);
        itemCardapioRepository.save(item3);

        ItemCardapio item4 = new ItemCardapio();
        item4.setNome("Água");
        item4.setPreco(2.0);
        item4.setCategoria(bebidas);
        item4.setDisponivelNaCozinha(true);
        itemCardapioRepository.save(item4);

        ItemCardapio item5 = new ItemCardapio();
        item5.setNome("Suco");
        item5.setPreco(6.0);
        item5.setCategoria(bebidas);
        item5.setDisponivelNaCozinha(true);
        itemCardapioRepository.save(item5);

        ItemCardapio item6 = new ItemCardapio();
        item6.setNome("Steak Premium");
        item6.setPreco(65.0);
        item6.setCategoria(pratos);
        item6.setDisponivelNaCozinha(true);
        itemCardapioRepository.save(item6);

        ItemCardapio item7 = new ItemCardapio();
        item7.setNome("Pizza Margherita");
        item7.setPreco(45.0);
        item7.setCategoria(pratos);
        item7.setDisponivelNaCozinha(true);
        itemCardapioRepository.save(item7);

        ItemCardapio item8 = new ItemCardapio();
        item8.setNome("Peixe Grelhado");
        item8.setPreco(55.0);
        item8.setCategoria(pratos);
        item8.setDisponivelNaCozinha(true);
        itemCardapioRepository.save(item8);

        ItemCardapio item9 = new ItemCardapio();
        item9.setNome("Salada Caesar");
        item9.setPreco(35.0);
        item9.setCategoria(pratos);
        item9.setDisponivelNaCozinha(true);
        itemCardapioRepository.save(item9);

        ItemCardapio item10 = new ItemCardapio();
        item10.setNome("Sorvete de Chocolate");
        item10.setPreco(15.0);
        item10.setCategoria(sobremesas);
        item10.setDisponivelNaCozinha(true);
        itemCardapioRepository.save(item10);
    }

    private void criarCardapio() {
        List<ItemCardapio> itens = itemCardapioRepository.findAll();
        if (itens.isEmpty()) {
            throw new RuntimeException("Nenhum item de cardápio foi criado");
        }

        Cardapio cardapio = new Cardapio();
        cardapio.setItens(new HashSet<>(itens));
        cardapioRepository.save(cardapio);
    }

    private void criarPedidos() {
        List<Cliente> clientes = clienteRepository.findAll();
        List<Cozinha> cozinhas = cozinhaRepository.findAll();
        List<ItemCardapio> itens = itemCardapioRepository.findAll();

        if (clientes.isEmpty() || cozinhas.isEmpty() || itens.isEmpty()) {
            throw new RuntimeException("Faltam dados para criar pedidos");
        }

        LocalDate hoje = LocalDate.now();
        LocalDate ontem = hoje.minusDays(1);

        for (int i = 0; i < 4; i++) {
            Pedido pedido = new Pedido();
            pedido.setNumero(i + 1);
            pedido.setDataPedido(hoje);
            pedido.setCliente(clientes.get(i % clientes.size()));
            pedido.setCozinha(cozinhas.get(i % cozinhas.size()));
            pedido.setItens(new HashSet<>());

            ItemPedido itemPedido1 = new ItemPedido();
            itemPedido1.setQuantidade(1);
            itemPedido1.setItemCardapio(itens.get(i % itens.size()));
            pedido.getItens().add(itemPedido1);

            ItemPedido itemPedido2 = new ItemPedido();
            itemPedido2.setQuantidade(2);
            itemPedido2.setItemCardapio(itens.get((i + 1) % itens.size()));
            pedido.getItens().add(itemPedido2);

            pedidoRepository.save(pedido);
        }

        for (int i = 4; i < 8; i++) {
            Pedido pedido = new Pedido();
            pedido.setNumero(i + 1);
            pedido.setDataPedido(ontem);
            pedido.setCliente(clientes.get(i % clientes.size()));
            pedido.setCozinha(cozinhas.get(i % cozinhas.size()));
            pedido.setItens(new HashSet<>());

            ItemPedido itemPedido1 = new ItemPedido();
            itemPedido1.setQuantidade(1);
            itemPedido1.setItemCardapio(itens.get(i % itens.size()));
            pedido.getItens().add(itemPedido1);

            ItemPedido itemPedido2 = new ItemPedido();
            itemPedido2.setQuantidade(3);
            itemPedido2.setItemCardapio(itens.get((i + 2) % itens.size()));
            pedido.getItens().add(itemPedido2);

            pedidoRepository.save(pedido);
        }
    }

    private void criarPagamentos() {
        Dinheiro dinheiro1 = new Dinheiro();
        dinheiro1.setValor(150.0);
        dinheiroRepository.save(dinheiro1);

        Dinheiro dinheiro2 = new Dinheiro();
        dinheiro2.setValor(120.0);
        dinheiroRepository.save(dinheiro2);

        Cartao cartao1 = new Cartao();
        cartao1.setValor(200.0);
        cartao1.setNroTransacao("123456789");
        cartaoRepository.save(cartao1);

        Cartao cartao2 = new Cartao();
        cartao2.setValor(180.0);
        cartao2.setNroTransacao("987654321");
        cartaoRepository.save(cartao2);
    }

    private void criarContas() {
        List<Pedido> pedidos = pedidoRepository.findAll();
        List<Caixa> caixas = caixaRepository.findAll();
        List<Pagamento> pagamentos = pagamentoRepository.findAll();

        if (pedidos.isEmpty() || caixas.isEmpty() || pagamentos.isEmpty()) {
            throw new RuntimeException("Faltam pedidos, caixas ou pagamentos para criar contas");
        }

        for (int i = 0; i < 4; i++) {
            Conta conta = new Conta();
            conta.setNome("Conta " + (i + 1));
            conta.setCaixa(caixas.get(i % caixas.size()));
            conta.setPedidos(new HashSet<>());
            conta.setPagamento(pagamentos.get(i % pagamentos.size()));

            conta.getPedidos().add(pedidos.get(i * 2 % pedidos.size()));
            if ((i * 2 + 1) < pedidos.size()) {
                conta.getPedidos().add(pedidos.get((i * 2 + 1) % pedidos.size()));
            }

            contaRepository.save(conta);
        }
    }
}
