package com.julio.trabalhodevbackend.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CriarPedidoRequest {

    @NotNull(message = "O ID da conta não pode ser nulo")
    @Positive(message = "O ID da conta deve ser positivo")
    private Long contaId;

    @NotNull(message = "O ID do cliente não pode ser nulo")
    @Positive(message = "O ID do cliente deve ser positivo")
    private Long clienteId;

    @NotNull(message = "O ID da cozinha não pode ser nulo")
    @Positive(message = "O ID da cozinha deve ser positivo")
    private Long cozinhaId;

    @NotEmpty(message = "O pedido deve conter pelo menos um item")
    @Valid
    private List<ItemPedidoRequest> itens;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ItemPedidoRequest {
        @NotNull(message = "O ID do item de cardápio não pode ser nulo")
        @Positive(message = "O ID do item de cardápio deve ser positivo")
        private Long itemCardapioId;

        @NotNull(message = "A quantidade não pode ser nula")
        @Positive(message = "A quantidade deve ser positiva")
        private Integer quantidade;
    }
}
