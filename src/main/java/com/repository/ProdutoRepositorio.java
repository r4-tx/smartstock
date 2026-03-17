package com.repository;

import com.model.entidade.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface ProdutoRepositorio extends JpaRepository<Produto, UUID> {
}
