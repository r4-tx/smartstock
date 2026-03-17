package com.smartstock.servico;

import com.smartstock.dto.requisicao.EnderecoEstoqueRequisicaoDTO;
import com.smartstock.dto.resposta.EnderecoEstoqueRespostaDTO;
import com.smartstock.excecao.EntidadeNaoEncontradaException;
import com.smartstock.excecao.RegraNegocioException;
import com.smartstock.modelo.entidade.EnderecoEstoque;
import com.smartstock.repositorio.EnderecoEstoqueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ServicoEndereco {

    private final EnderecoEstoqueRepository enderecoRepository;
    private final ServicoLogAtividade servicoLogAtividade;

    @Transactional
    public EnderecoEstoqueRespostaDTO cadastrar(EnderecoEstoqueRequisicaoDTO dto) {
        if (enderecoRepository.findByCodigo(dto.getCodigo()).isPresent()) {
            throw new RegraNegocioException("Já existe um endereço com o código informado");
        }

        EnderecoEstoque endereco = EnderecoEstoque.builder()
                .codigo(dto.getCodigo())
                .tipo(dto.getTipo())
                .nivel(dto.getNivel())
                .posicao(dto.getPosicao())
                .build();

        endereco = enderecoRepository.save(endereco);
        servicoLogAtividade.registrarLog("CRIACAO", "EnderecoEstoque", "Endereço cadastrado: " + endereco.getCodigo());

        return EnderecoEstoqueRespostaDTO.deEntidade(endereco);
    }

    public List<EnderecoEstoqueRespostaDTO> listarTodos() {
        return enderecoRepository.findAll().stream()
                .map(EnderecoEstoqueRespostaDTO::deEntidade)
                .collect(Collectors.toList());
    }

    public EnderecoEstoqueRespostaDTO buscarPorId(UUID id) {
        return EnderecoEstoqueRespostaDTO.deEntidade(buscarEntidadePorId(id));
    }

    protected EnderecoEstoque buscarEntidadePorId(UUID id) {
        return enderecoRepository.findById(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Endereço não encontrado"));
    }

    @Transactional
    public void excluir(UUID id) {
        EnderecoEstoque endereco = buscarEntidadePorId(id);
        enderecoRepository.delete(endereco);
        servicoLogAtividade.registrarLog("EXCLUSAO", "EnderecoEstoque", "Endereço excluído: " + endereco.getCodigo());
    }
}
