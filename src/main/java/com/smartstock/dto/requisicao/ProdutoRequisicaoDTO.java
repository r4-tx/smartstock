package com.smartstock.dto.requisicao;

import com.smartstock.modelo.enumeracao.TipoProduto;
import com.smartstock.modelo.enumeracao.UnidadeMedida;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProdutoRequisicaoDTO {

    @NotBlank(message = "O código do produto não pode estar em branco")
    private String codigo;

    @NotBlank(message = "A descrição do produto é obrigatória")
    private String descricao;

    @NotNull(message = "O tipo de produto é obrigatório")
    private TipoProduto tipo;

    @NotNull(message = "A unidade de medida é obrigatória")
    private UnidadeMedida unidade;

    @NotNull(message = "O nível crítico é obrigatório")
    @Min(value = 0, message = "O nível crítico não pode ser negativo")
    private Integer nivelCritico;
}
