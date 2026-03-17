package com.smartstock.controlador;

import com.smartstock.dto.requisicao.LoteRequisicaoDTO;
import com.smartstock.dto.resposta.LoteRespostaDTO;
import com.smartstock.servico.ServicoLote;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/lotes")
@RequiredArgsConstructor
public class ControladorLote {

    private final ServicoLote servicoLote;

    @PostMapping
    public ResponseEntity<LoteRespostaDTO> cadastrar(@Valid @RequestBody LoteRequisicaoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicoLote.cadastrar(dto));
    }

    @GetMapping("/produto/{produtoId}")
    public ResponseEntity<List<LoteRespostaDTO>> listarPorProduto(@PathVariable UUID produtoId) {
        return ResponseEntity.ok(servicoLote.listarPorProduto(produtoId));
    }
}
