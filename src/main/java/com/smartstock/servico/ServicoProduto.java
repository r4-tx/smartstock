package com.smartstock.servico;

import com.smartstock.dto.requisicao.ProdutoRequisicaoDTO;
import com.smartstock.dto.resposta.ProdutoRespostaDTO;
import com.smartstock.excecao.EntidadeNaoEncontradaException;
import com.smartstock.excecao.RegraNegocioException;
import com.smartstock.modelo.entidade.Produto;
import com.smartstock.repositorio.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ServicoProduto {

    private final ProdutoRepository produtoRepository;
    private final ServicoLogAtividade servicoLogAtividade;

    @Transactional
    public ProdutoRespostaDTO cadastrar(ProdutoRequisicaoDTO dto) {
        if (produtoRepository.findByCodigo(dto.getCodigo()).isPresent()) {
            throw new RegraNegocioException("Já existe um produto com o código informado");
        }

        Produto produto = Produto.builder()
                .codigo(dto.getCodigo())
                .descricao(dto.getDescricao())
                .tipo(dto.getTipo())
                .unidade(dto.getUnidade())
                .nivelCritico(dto.getNivelCritico())
                .build();

        produto = produtoRepository.save(produto);
        servicoLogAtividade.registrarLog("CRIACAO", "Produto", "Produto cadastrado: " + produto.getCodigo());

        return ProdutoRespostaDTO.deEntidade(produto);
    }

    public List<ProdutoRespostaDTO> listarTodos() {
        return produtoRepository.findAll().stream()
                .map(ProdutoRespostaDTO::deEntidade)
                .collect(Collectors.toList());
    }

    public ProdutoRespostaDTO buscarPorId(UUID id) {
        return ProdutoRespostaDTO.deEntidade(buscarEntidadePorId(id));
    }

    protected Produto buscarEntidadePorId(UUID id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Produto não encontrado"));
    }

    @Transactional
    public void excluir(UUID id) {
        Produto produto = buscarEntidadePorId(id);
        produtoRepository.delete(produto);
        servicoLogAtividade.registrarLog("EXCLUSAO", "Produto", "Produto excluído: " + produto.getCodigo());
    }
}
