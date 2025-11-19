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
public class Cheque extends Pagamento {

    @NotBlank(message = "O número do cheque não pode estar vazio")
    @Column(nullable = false, unique = true, length = 20)
    private String numero;

}
