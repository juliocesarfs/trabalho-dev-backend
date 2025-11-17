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
@Table(name = "mesa")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Mesa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "O número da mesa não pode ser nulo")
    @Positive(message = "O número da mesa deve ser positivo")
    @Column(nullable = false)
    private Integer numero;

    @Column(nullable = false)
    private Boolean disponivel = true;

    @Column(length = 500)
    private String descricao;

    @Column(name = "data_criacao", nullable = false, updatable = false)
    private LocalDateTime dataCriacao = LocalDateTime.now();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurante_id", nullable = false)
    private Restaurante restaurante;

    @ManyToMany(mappedBy = "mesas", fetch = FetchType.LAZY)
    private Set<Garcom> garcons = new HashSet<>();

    @OneToMany(mappedBy = "mesa", fetch = FetchType.LAZY, cascade = CascadeType.REMOVE)
    private Set<Pedido> pedidos = new HashSet<>();

}
