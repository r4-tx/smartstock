package com.smartstock.controlador;

import com.smartstock.dto.requisicao.EnderecoEstoqueRequisicaoDTO;
import com.smartstock.dto.resposta.EnderecoEstoqueRespostaDTO;
import com.smartstock.servico.ServicoEndereco;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/enderecos")
@RequiredArgsConstructor
public class ControladorEndereco {

    private final ServicoEndereco servicoEndereco;

    @PostMapping
    public ResponseEntity<EnderecoEstoqueRespostaDTO> cadastrar(@Valid @RequestBody EnderecoEstoqueRequisicaoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicoEndereco.cadastrar(dto));
    }

    @GetMapping
    public ResponseEntity<List<EnderecoEstoqueRespostaDTO>> listarTodos() {
        return ResponseEntity.ok(servicoEndereco.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EnderecoEstoqueRespostaDTO> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(servicoEndereco.buscarPorId(id));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('GERENTE')")
    public ResponseEntity<Void> excluir(@PathVariable UUID id) {
        servicoEndereco.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
