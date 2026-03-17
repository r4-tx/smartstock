package com.smartstock.dto.requisicao;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LoteRequisicaoDTO {

    @NotNull(message = "O ID do produto é obrigatório")
    private UUID produtoId;

    @NotNull(message = "A data de entrada é obrigatória")
    private LocalDate dataEntrada;

    @NotNull(message = "A data de validade é obrigatória")
    @Future(message = "A data de validade deve ser no futuro")
    private LocalDate dataValidade;

    @NotNull(message = "A quantidade é obrigatória")
    @Min(value = 1, message = "A quantidade deve ser maior que zero")
    private Integer quantidade;
}
