package com.smartstock.servico;

import com.smartstock.modelo.entidade.LogAtividade;
import com.smartstock.modelo.entidade.Usuario;
import com.smartstock.repositorio.LogAtividadeRepository;
import com.smartstock.repositorio.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ServicoLogAtividade {

    private final LogAtividadeRepository logAtividadeRepository;
    private final UsuarioRepository usuarioRepository;

    public void registrarLog(String acao, String entidadeAfetada, String detalhes) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String userEmail;
        if (principal instanceof UserDetails) {
            userEmail = ((UserDetails) principal).getUsername();
        } else {
            userEmail = principal.toString();
        }

        Usuario usuario = usuarioRepository.findByEmail(userEmail).orElse(null);

        if (usuario != null) {
            LogAtividade log = LogAtividade.builder()
                    .acao(acao)
                    .entidadeAfetada(entidadeAfetada)
                    .detalhes(detalhes)
                    .dataHora(LocalDateTime.now())
                    .usuario(usuario)
                    .build();
            logAtividadeRepository.save(log);
        }
    }
}
