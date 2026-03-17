package com.smartstock.utilitario;

import com.smartstock.modelo.entidade.Usuario;
import com.smartstock.modelo.enumeracao.PerfilUsuario;
import com.smartstock.repositorio.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
@Slf4j
public class CargaInicialDados implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        log.info("Verificando necessidade de carga inicial de dados...");

        Optional<Usuario> admin = usuarioRepository.findByEmail("admin@smartstock.com");

        if (admin.isEmpty()) {
            Usuario usuarioAdmin = Usuario.builder()
                    .nome("Administrador Sistema")
                    .email("admin@smartstock.com")
                    .senha(passwordEncoder.encode("admin123"))
                    .perfil(PerfilUsuario.GERENTE)
                    .ativo(true)
                    .build();

            usuarioRepository.save(usuarioAdmin);
            log.info("Usuário ADMIN criado com sucesso (email: admin@smartstock.com / senha: admin123)");
        }

        Optional<Usuario> operador = usuarioRepository.findByEmail("operador@smartstock.com");

        if (operador.isEmpty()) {
            Usuario usuarioOperador = Usuario.builder()
                    .nome("Operador Logístico")
                    .email("operador@smartstock.com")
                    .senha(passwordEncoder.encode("operador123"))
                    .perfil(PerfilUsuario.OPERADOR)
                    .ativo(true)
                    .build();

            usuarioRepository.save(usuarioOperador);
            log.info("Usuário OPERADOR criado com sucesso (email: operador@smartstock.com / senha: operador123)");
        }
    }
}
