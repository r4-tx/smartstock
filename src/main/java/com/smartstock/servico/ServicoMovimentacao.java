package com.smartstock.servico;

import com.smartstock.dto.requisicao.MovimentacaoEstoqueRequisicaoDTO;
import com.smartstock.dto.resposta.MovimentacaoEstoqueRespostaDTO;
import com.smartstock.excecao.RegraNegocioException;
import com.smartstock.modelo.entidade.Lote;
import com.smartstock.modelo.entidade.MovimentacaoEstoque;
import com.smartstock.modelo.entidade.Produto;
import com.smartstock.modelo.entidade.Usuario;
import com.smartstock.modelo.enumeracao.PoliticaArmazenamento;
import com.smartstock.modelo.enumeracao.TipoMovimentacao;
import com.smartstock.repositorio.LoteRepository;
import com.smartstock.repositorio.MovimentacaoEstoqueRepository;
import com.smartstock.repositorio.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ServicoMovimentacao {

    private final MovimentacaoEstoqueRepository movimentacaoRepository;
    private final LoteRepository loteRepository;
    private final ServicoProduto servicoProduto;
    private final ServicoLote servicoLote;
    private final UsuarioRepository usuarioRepository;
    private final ServicoLogAtividade servicoLogAtividade;

    @Transactional
    public MovimentacaoEstoqueRespostaDTO registrarMovimentacao(MovimentacaoEstoqueRequisicaoDTO dto) {
        Produto produto = servicoProduto.buscarEntidadePorId(dto.getProdutoId());
        Lote lote = dto.getLoteId() != null ? servicoLote.buscarEntidadePorId(dto.getLoteId()) : null;

        if (dto.getTipo() == TipoMovimentacao.AJUSTE
                && (dto.getJustificativa() == null || dto.getJustificativa().isBlank())) {
            throw new RegraNegocioException("Justificativa é obrigatória para movimentações de AJUSTE");
        }

        if (dto.getTipo() == TipoMovimentacao.SAIDA || dto.getTipo() == TipoMovimentacao.TRANSFERENCIA) {
            if (lote == null) {
                throw new RegraNegocioException("Lote é obrigatório para SAIDA ou TRANSFERENCIA");
            }
            servicoLote.reduzirQuantidade(lote.getId(), dto.getQuantidade());
        } else if (dto.getTipo() == TipoMovimentacao.ENTRADA) {
            if (lote == null) {
                throw new RegraNegocioException("Lote é obrigatório para ENTRADA");
            }
            servicoLote.aumentarQuantidade(lote.getId(), dto.getQuantidade());
        }

        Usuario responsavel = buscarUsuarioLogado();

        MovimentacaoEstoque movimentacao = MovimentacaoEstoque.builder()
                .produto(produto)
                .lote(lote)
                .tipo(dto.getTipo())
                .quantidade(dto.getQuantidade())
                .dataHora(LocalDateTime.now())
                .responsavel(responsavel)
                .justificativa(dto.getJustificativa())
                .build();

        movimentacao = movimentacaoRepository.save(movimentacao);

        servicoLogAtividade.registrarLog("CRIACAO", "MovimentacaoEstoque",
                dto.getTipo().name() + " de " + dto.getQuantidade() + " itens do produto " + produto.getCodigo());

        // Verificação de Alerta de Nível Crítico após movimentação de saída
        verificarNivelCritico(produto);

        return MovimentacaoEstoqueRespostaDTO.deEntidade(movimentacao);
    }

    public List<MovimentacaoEstoqueRespostaDTO> listarTodas() {
        return movimentacaoRepository.findAll().stream()
                .map(MovimentacaoEstoqueRespostaDTO::deEntidade)
                .collect(Collectors.toList());
    }

    public Lote sugerirLoteParaSaida(UUID produtoId, PoliticaArmazenamento politica) {
        List<Lote> lotes;
        if (politica == PoliticaArmazenamento.FEFO) {
            lotes = loteRepository.findLotesDisponiveisPorProdutoOrderByDataValidadeAsc(produtoId);
        } else {
            lotes = loteRepository.findLotesDisponiveisPorProdutoOrderByDataEntradaAsc(produtoId);
        }

        if (lotes.isEmpty()) {
            throw new RegraNegocioException("Não há lotes com saldo disponível para este produto");
        }

        return lotes.get(0);
    }

    private Usuario buscarUsuarioLogado() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String userEmail = ((UserDetails) principal).getUsername();
        return usuarioRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RegraNegocioException("Usuário logado não encontrado no banco de dados"));
    }

    private void verificarNivelCritico(Produto produto) {
        Integer quantidadeTotal = loteRepository.findByProdutoId(produto.getId()).stream()
                .mapToInt(Lote::getQuantidade)
                .sum();

        if (quantidadeTotal < produto.getNivelCritico()) {
            servicoLogAtividade.registrarLog("ALERTA", "Produto",
                    "Estoque do produto " + produto.getCodigo() + " abaixo do nível crítico (" + quantidadeTotal + "/"
                            + produto.getNivelCritico() + ")");
            // Aqui no futuro poderia disparar email, notificar via WebSocket, etc.
        }
    }
}
