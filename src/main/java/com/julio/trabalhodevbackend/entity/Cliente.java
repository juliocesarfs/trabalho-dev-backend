package com.julio.trabalhodevbackend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Entity
@Table(name = "cliente")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome do cliente não pode estar vazio")
    @Column(nullable = false, length = 100)
    private String nome;

    @NotNull(message = "A hora de chegada do cliente não pode ser nula")
    @Column(nullable = false)
    private LocalTime horaChegada;

    @Column
    private LocalTime horaSaida;

}
