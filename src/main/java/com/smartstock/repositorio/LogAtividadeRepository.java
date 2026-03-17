package com.smartstock.repositorio;

import com.smartstock.modelo.entidade.LogAtividade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface LogAtividadeRepository extends JpaRepository<LogAtividade, UUID> {
}
