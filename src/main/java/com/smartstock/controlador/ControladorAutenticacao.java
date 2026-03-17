package com.smartstock.controlador;

import com.smartstock.dto.requisicao.AutenticacaoDTO;
import com.smartstock.dto.resposta.AutenticacaoRespostaDTO;
import com.smartstock.servico.ServicoUsuario;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class ControladorAutenticacao {

    private final ServicoUsuario servicoUsuario;

    @PostMapping("/login")
    public ResponseEntity<AutenticacaoRespostaDTO> autenticar(@Valid @RequestBody AutenticacaoDTO requisicao) {
        return ResponseEntity.ok(servicoUsuario.autenticar(requisicao));
    }
}
