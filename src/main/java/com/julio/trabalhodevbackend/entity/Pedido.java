package com.julio.trabalhodevbackend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "pedido")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "O número do pedido não pode ser nulo")
    @Positive(message = "O número do pedido deve ser positivo")
    @Column(nullable = false)
    private Integer numero;

    @NotNull(message = "A hora do pedido não pode ser nula")
    @Column(name = "horario_pedido", nullable = false)
    private LocalDateTime horarioPedido;

    @Column(name = "data_abertura_pedida")
    private LocalDateTime dataAberturaPedida;

    @Column(name = "data_conclusao")
    private LocalDateTime dataConclusao;

    @Positive(message = "O valor total deve ser positivo")
    @Column(nullable = false)
    private Double valorTotal = 0.0;

    @Column(length = 500)
    private String observacoes;

    @Column(nullable = false)
    private String status = "ABERTO"; // ABERTO, EM_PREPARACAO, PRONTO, ENTREGUE, CANCELADO

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mesa_id")
    private Mesa mesa;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "conta_id")
    private Conta conta;

    @OneToMany(mappedBy = "pedido", fetch = FetchType.LAZY, cascade = CascadeType.REMOVE)
    private Set<ItemPedido> itens = new HashSet<>();

}
