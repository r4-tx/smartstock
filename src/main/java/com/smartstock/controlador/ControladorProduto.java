package com.smartstock.controlador;

import com.smartstock.dto.requisicao.ProdutoRequisicaoDTO;
import com.smartstock.dto.resposta.ProdutoRespostaDTO;
import com.smartstock.servico.ServicoProduto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/produtos")
@RequiredArgsConstructor
public class ControladorProduto {

    private final ServicoProduto servicoProduto;

    @PostMapping
    public ResponseEntity<ProdutoRespostaDTO> cadastrar(@Valid @RequestBody ProdutoRequisicaoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicoProduto.cadastrar(dto));
    }

    @GetMapping
    public ResponseEntity<List<ProdutoRespostaDTO>> listarTodos() {
        return ResponseEntity.ok(servicoProduto.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoRespostaDTO> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(servicoProduto.buscarPorId(id));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('GERENTE')")
    public ResponseEntity<Void> excluir(@PathVariable UUID id) {
        servicoProduto.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
