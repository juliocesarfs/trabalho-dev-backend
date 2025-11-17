package com.julio.trabalhodevbackend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "item_pedido")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ItemPedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "A quantidade não pode ser nula")
    @Positive(message = "A quantidade deve ser positiva")
    @Column(nullable = false)
    private Double quantidade;

    @Positive(message = "O valor unitário deve ser positivo")
    @Column(nullable = false)
    private Double valorUnitario;

    @Positive(message = "O valor total deve ser positivo")
    @Column(nullable = false)
    private Double valorTotal;

    @Column(length = 500)
    private String observacoes;

    @Column(nullable = false)
    private String status = "PENDENTE"; // PENDENTE, PREPARANDO, PRONTO, ENTREGUE, CANCELADO

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pedido_id", nullable = false)
    private Pedido pedido;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_cardapio_id", nullable = false)
    private ItemCardapio itemCardapio;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cozinha_id")
    private Cozinha cozinha;

}
