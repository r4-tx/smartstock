package com.smartstock.dto.requisicao;

import com.smartstock.modelo.enumeracao.TipoMovimentacao;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MovimentacaoEstoqueRequisicaoDTO {

    @NotNull(message = "O ID do produto é obrigatório")
    private UUID produtoId;

    private UUID loteId; // Opcional, o sistema pode sugerir (FIFO/FEFO) dependendo da operação

    @NotNull(message = "O tipo de movimentação é obrigatório")
    private TipoMovimentacao tipo;

    @NotNull(message = "A quantidade é obrigatória")
    @Min(value = 1, message = "A quantidade deve ser maior que zero")
    private Integer quantidade;

    private String justificativa; // Obrigatório para o tipo AJUSTE (validação no serviço)
}
