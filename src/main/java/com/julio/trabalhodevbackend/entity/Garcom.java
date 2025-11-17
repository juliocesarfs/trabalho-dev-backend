package com.julio.trabalhodevbackend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "garcom")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Garcom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false, unique = true)
    private Usuario usuario;

    @Column(nullable = false)
    private Integer numeroMatricula;

    @Column(length = 500)
    private String descricao;

    @Column(nullable = false)
    private Boolean ativo = true;

    @Column(name = "data_contratacao", nullable = false, updatable = false)
    private LocalDateTime dataContratacao = LocalDateTime.now();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "garcom_mesa",
            joinColumns = @JoinColumn(name = "garcom_id"),
            inverseJoinColumns = @JoinColumn(name = "mesa_id")
    )
    private Set<Mesa> mesas = new HashSet<>();

    @OneToMany(mappedBy = "garcom", fetch = FetchType.LAZY)
    private Set<Cardapio> cardapios = new HashSet<>();

}
