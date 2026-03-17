package com.smartstock.dto.resposta;

import com.smartstock.modelo.entidade.EnderecoEstoque;
import com.smartstock.modelo.enumeracao.NivelEndereco;
import com.smartstock.modelo.enumeracao.TipoEndereco;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EnderecoEstoqueRespostaDTO {

    private UUID id;
    private String codigo;
    private TipoEndereco tipo;
    private NivelEndereco nivel;
    private String posicao;

    public static EnderecoEstoqueRespostaDTO deEntidade(EnderecoEstoque endereco) {
        return EnderecoEstoqueRespostaDTO.builder()
                .id(endereco.getId())
                .codigo(endereco.getCodigo())
                .tipo(endereco.getTipo())
                .nivel(endereco.getNivel())
                .posicao(endereco.getPosicao())
                .build();
    }
}
