package com.smartstock.dto.requisicao;

import com.smartstock.modelo.enumeracao.NivelEndereco;
import com.smartstock.modelo.enumeracao.TipoEndereco;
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
public class EnderecoEstoqueRequisicaoDTO {

    @NotBlank(message = "O código do endereço é obrigatório")
    private String codigo;

    @NotNull(message = "O tipo do endereço é obrigatório")
    private TipoEndereco tipo;

    @NotNull(message = "O nível do endereço é obrigatório")
    private NivelEndereco nivel;

    @NotBlank(message = "A posição do endereço é obrigatória")
    private String posicao;
}
