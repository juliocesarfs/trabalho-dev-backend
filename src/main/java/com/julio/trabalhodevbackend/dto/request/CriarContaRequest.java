package com.julio.trabalhodevbackend.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CriarContaRequest {

    @NotNull(message = "O ID da mesa não pode ser nulo")
    @Positive(message = "O ID da mesa deve ser positivo")
    private Long mesaId;

    @NotNull(message = "O ID do caixa não pode ser nulo")
    @Positive(message = "O ID do caixa deve ser positivo")
    private Long caixaId;

    @NotNull(message = "O nome da conta não pode ser nulo")
    private String nome;
}
