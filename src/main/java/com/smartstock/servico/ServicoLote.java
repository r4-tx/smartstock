package com.smartstock.servico;

import com.smartstock.dto.requisicao.LoteRequisicaoDTO;
import com.smartstock.dto.resposta.LoteRespostaDTO;
import com.smartstock.excecao.EntidadeNaoEncontradaException;
import com.smartstock.excecao.RegraNegocioException;
import com.smartstock.modelo.entidade.Lote;
import com.smartstock.modelo.entidade.Produto;
import com.smartstock.repositorio.LoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ServicoLote {

    private final LoteRepository loteRepository;
    private final ServicoProduto servicoProduto;
    private final ServicoLogAtividade servicoLogAtividade;

    @Transactional
    public LoteRespostaDTO cadastrar(LoteRequisicaoDTO dto) {
        if (dto.getDataValidade().isBefore(dto.getDataEntrada())) {
            throw new RegraNegocioException("A data de validade não pode ser anterior à data de entrada");
        }

        Produto produto = servicoProduto.buscarEntidadePorId(dto.getProdutoId());

        Lote lote = Lote.builder()
                .produto(produto)
                .dataEntrada(dto.getDataEntrada())
                .dataValidade(dto.getDataValidade())
                .quantidade(dto.getQuantidade())
                .build();

        lote = loteRepository.save(lote);
        servicoLogAtividade.registrarLog("CRIACAO", "Lote", "Lote criado para produto " + produto.getCodigo());

        return LoteRespostaDTO.deEntidade(lote);
    }

    public List<LoteRespostaDTO> listarPorProduto(UUID produtoId) {
        return loteRepository.findByProdutoId(produtoId).stream()
                .map(LoteRespostaDTO::deEntidade)
                .collect(Collectors.toList());
    }

    protected Lote buscarEntidadePorId(UUID id) {
        return loteRepository.findById(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Lote não encontrado"));
    }

    @Transactional
    public void reduzirQuantidade(UUID id, Integer quantidadeSair) {
        Lote lote = buscarEntidadePorId(id);

        if (lote.getQuantidade() < quantidadeSair) {
            throw new RegraNegocioException("Quantidade insuficiente no lote " + lote.getId() + " para o produto "
                    + lote.getProduto().getCodigo());
        }

        lote.setQuantidade(lote.getQuantidade() - quantidadeSair);
        loteRepository.save(lote);
    }

    @Transactional
    public void aumentarQuantidade(UUID id, Integer quantidadeEntrar) {
        Lote lote = buscarEntidadePorId(id);
        lote.setQuantidade(lote.getQuantidade() + quantidadeEntrar);
        loteRepository.save(lote);
    }
}
