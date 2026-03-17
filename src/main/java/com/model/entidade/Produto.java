package com.model.entidade;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "produtos")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true, nullable = false)
    private String codigo;

    @Column(nullable = false)
    private String descricao;

    @Column(nullable = false)
    private String tipo;

    @Column(nullable = false)
    private String unidadeVenda;

    @Column(nullable = false)
    private Integer nivelCritico;

    // getters e setters
}
