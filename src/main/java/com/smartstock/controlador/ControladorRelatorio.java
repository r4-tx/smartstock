package com.smartstock.controlador;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/relatorios")
public class ControladorRelatorio {

    // PLACEHOLDER: Estrutura inicial para futura geração de relatórios (PDF, Excel,
    // Dashboards)

    @GetMapping("/estoque-baixo")
    @PreAuthorize("hasAnyRole('GERENTE', 'OPERADOR')")
    public ResponseEntity<Map<String, String>> relatorioEstoqueBaixo() {
        return ResponseEntity.ok(Map.of("mensagem", "Endpoint de relatório de estoque baixo em construção"));
    }

    @GetMapping("/movimentacoes-mensais")
    @PreAuthorize("hasRole('GERENTE')")
    public ResponseEntity<Map<String, String>> relatorioMovimentacoes() {
        return ResponseEntity.ok(Map.of("mensagem", "Endpoint de relatório de movimentações em construção"));
    }
}
