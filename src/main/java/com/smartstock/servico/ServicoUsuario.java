package com.smartstock.servico;

import com.smartstock.dto.requisicao.AutenticacaoDTO;
import com.smartstock.dto.resposta.AutenticacaoRespostaDTO;
import com.smartstock.modelo.entidade.Usuario;
import com.smartstock.repositorio.UsuarioRepository;
import com.smartstock.seguranca.ServicoJwt;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ServicoUsuario {

    private final UsuarioRepository usuarioRepository;
    private final ServicoJwt jwtService;
    private final AuthenticationManager authenticationManager;

    public AutenticacaoRespostaDTO autenticar(AutenticacaoDTO request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getEmail(),
                            request.getSenha()));
        } catch (AuthenticationException e) {
            throw new com.smartstock.excecao.RegraNegocioException("Credenciais inválidas");
        }

        Usuario usuario = usuarioRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new com.smartstock.excecao.EntidadeNaoEncontradaException("Usuário não encontrado"));

        String token = jwtService.gerarToken(usuario);

        return AutenticacaoRespostaDTO.builder()
                .token(token)
                .build();
    }
}
