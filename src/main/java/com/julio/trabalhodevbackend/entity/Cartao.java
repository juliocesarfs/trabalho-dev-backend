package com.julio.trabalhodevbackend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Cartao extends Pagamento {

    @NotBlank(message = "O número da transação não pode estar vazio")
    @Column(nullable = false, unique = true, length = 50)
    private String nroTransacao;
}
