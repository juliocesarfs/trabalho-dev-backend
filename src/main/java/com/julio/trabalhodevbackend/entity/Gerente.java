package com.julio.trabalhodevbackend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "gerente")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Gerente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false, unique = true)
    private Usuario usuario;

    @Column(length = 100)
    private String especialidade;

    @Column(length = 500)
    private String descricao;

    @OneToOne(mappedBy = "gerente", fetch = FetchType.LAZY)
    private Caixa caixa;

    @OneToMany(mappedBy = "gerente", fetch = FetchType.LAZY, cascade = CascadeType.REMOVE)
    private Set<Conta> contas = new HashSet<>();

}
