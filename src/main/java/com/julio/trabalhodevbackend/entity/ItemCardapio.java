package com.julio.trabalhodevbackend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "item_cardapio")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ItemCardapio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome do item não pode estar vazio")
    @Column(nullable = false, length = 200)
    private String nome;

    @Column(length = 500)
    private String ingredientes;

    @Positive(message = "O preço deve ser positivo")
    @Column(nullable = false)
    private Double preco;

    @Column(nullable = false)
    private Boolean disponível = true;

    @Column(nullable = false)
    private Boolean disponívelNaCozinha = true;

    @Column(length = 500)
    private String descricao;

    @Column(name = "tempo_preparacao")
    private Integer tempoPreparacao; // em minutos

    @Column(nullable = false)
    private Boolean ativo = true;

    @Column(name = "data_criacao", nullable = false, updatable = false)
    private LocalDateTime dataCriacao = LocalDateTime.now();

    @Column(name = "data_atualizacao")
    private LocalDateTime dataAtualizacao = LocalDateTime.now();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cardapio_id")
    private Cardapio cardapio;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    @OneToMany(mappedBy = "itemCardapio", fetch = FetchType.LAZY, cascade = CascadeType.REMOVE)
    private Set<ItemPedido> itensPedido = new HashSet<>();

}
