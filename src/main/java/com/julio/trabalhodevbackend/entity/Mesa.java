package com.julio.trabalhodevbackend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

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

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "mesa_garcom",
            joinColumns = @JoinColumn(name = "mesa_id"),
            inverseJoinColumns = @JoinColumn(name = "garcom_id")
    )
    private Set<Garcom> garcons = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "mesa_id")
    private Set<Conta> contas = new HashSet<>();

}
