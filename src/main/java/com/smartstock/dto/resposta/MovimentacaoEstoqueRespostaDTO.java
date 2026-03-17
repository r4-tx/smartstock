package com.smartstock.dto.resposta;

import com.smartstock.modelo.entidade.MovimentacaoEstoque;
import com.smartstock.modelo.enumeracao.TipoMovimentacao;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MovimentacaoEstoqueRespostaDTO {

    private UUID id;
    private ProdutoRespostaDTO produto;
    private LoteRespostaDTO lote;
    private TipoMovimentacao tipo;
    private Integer quantidade;
    private LocalDateTime dataHora;
    private String justificativa;
    private String nomeResponsavel;

    public static MovimentacaoEstoqueRespostaDTO deEntidade(MovimentacaoEstoque movimentacao) {
        return MovimentacaoEstoqueRespostaDTO.builder()
                .id(movimentacao.getId())
                .produto(ProdutoRespostaDTO.deEntidade(movimentacao.getProduto()))
                .lote(movimentacao.getLote() != null ? LoteRespostaDTO.deEntidade(movimentacao.getLote()) : null)
                .tipo(movimentacao.getTipo())
                .quantidade(movimentacao.getQuantidade())
                .dataHora(movimentacao.getDataHora())
                .justificativa(movimentacao.getJustificativa())
                .nomeResponsavel(movimentacao.getResponsavel() != null ? movimentacao.getResponsavel().getNome() : null)
                .build();
    }
}
