package com.smartstock.dto.resposta;

import com.smartstock.modelo.entidade.Lote;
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
public class LoteRespostaDTO {

    private UUID id;
    private ProdutoRespostaDTO produto;
    private LocalDate dataEntrada;
    private LocalDate dataValidade;
    private Integer quantidade;

    public static LoteRespostaDTO deEntidade(Lote lote) {
        return LoteRespostaDTO.builder()
                .id(lote.getId())
                .produto(ProdutoRespostaDTO.deEntidade(lote.getProduto()))
                .dataEntrada(lote.getDataEntrada())
                .dataValidade(lote.getDataValidade())
                .quantidade(lote.getQuantidade())
                .build();
    }
}
