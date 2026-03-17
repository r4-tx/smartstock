package com.smartstock.dto.resposta;

import com.smartstock.modelo.entidade.Produto;
import com.smartstock.modelo.enumeracao.TipoProduto;
import com.smartstock.modelo.enumeracao.UnidadeMedida;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProdutoRespostaDTO {

    private UUID id;
    private String codigo;
    private String descricao;
    private TipoProduto tipo;
    private UnidadeMedida unidade;
    private Integer nivelCritico;

    public static ProdutoRespostaDTO deEntidade(Produto produto) {
        return ProdutoRespostaDTO.builder()
                .id(produto.getId())
                .codigo(produto.getCodigo())
                .descricao(produto.getDescricao())
                .tipo(produto.getTipo())
                .unidade(produto.getUnidade())
                .nivelCritico(produto.getNivelCritico())
                .build();
    }
}
