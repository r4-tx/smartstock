package com.smartstock.repositorio;

import com.smartstock.modelo.entidade.EnderecoEstoque;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface EnderecoEstoqueRepository extends JpaRepository<EnderecoEstoque, UUID> {
    Optional<EnderecoEstoque> findByCodigo(String codigo);
}
