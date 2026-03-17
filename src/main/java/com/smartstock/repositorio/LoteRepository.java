package com.smartstock.repositorio;

import com.smartstock.modelo.entidade.Lote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface LoteRepository extends JpaRepository<Lote, UUID> {
    List<Lote> findByProdutoId(UUID produtoId);

    @Query("SELECT l FROM Lote l WHERE l.produto.id = :produtoId AND l.quantidade > 0 ORDER BY l.dataValidade ASC")
    List<Lote> findLotesDisponiveisPorProdutoOrderByDataValidadeAsc(UUID produtoId);

    @Query("SELECT l FROM Lote l WHERE l.produto.id = :produtoId AND l.quantidade > 0 ORDER BY l.dataEntrada ASC")
    List<Lote> findLotesDisponiveisPorProdutoOrderByDataEntradaAsc(UUID produtoId);
}
