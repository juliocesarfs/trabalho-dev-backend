package com.julio.trabalhodevbackend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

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
    @Column(nullable = false, length = 100)
    private String nome;

    @Column(length = 500)
    private String ingredientes;

    @Positive(message = "O preço deve ser positivo")
    @Column(nullable = false)
    private Double preco;

    @Column(name = "disponivel_na_cozinha", nullable = false)
    private Boolean disponivelNaCozinha = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;

}
