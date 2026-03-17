package com.smartstock.controlador;

import com.smartstock.dto.requisicao.MovimentacaoEstoqueRequisicaoDTO;
import com.smartstock.dto.resposta.MovimentacaoEstoqueRespostaDTO;
import com.smartstock.modelo.enumeracao.PoliticaArmazenamento;
import com.smartstock.servico.ServicoMovimentacao;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/movimentacoes")
@RequiredArgsConstructor
public class ControladorMovimentacao {

    private final ServicoMovimentacao servicoMovimentacao;

    @PostMapping
    public ResponseEntity<MovimentacaoEstoqueRespostaDTO> registrarMovimentacao(
            @Valid @RequestBody MovimentacaoEstoqueRequisicaoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicoMovimentacao.registrarMovimentacao(dto));
    }

    @GetMapping
    public ResponseEntity<List<MovimentacaoEstoqueRespostaDTO>> listarTodas() {
        return ResponseEntity.ok(servicoMovimentacao.listarTodas());
    }

    @GetMapping("/sugerir-lote")
    public ResponseEntity<UUID> sugerirLoteSaida(@RequestParam UUID produtoId,
            @RequestParam PoliticaArmazenamento politica) {
        return ResponseEntity.ok(servicoMovimentacao.sugerirLoteParaSaida(produtoId, politica).getId());
    }
}
