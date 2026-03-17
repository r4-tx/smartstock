package com.smartstock.modelo.entidade;

import com.smartstock.modelo.enumeracao.NivelEndereco;
import com.smartstock.modelo.enumeracao.TipoEndereco;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "tb_endereco_estoque")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EnderecoEstoque {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String codigo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoEndereco tipo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NivelEndereco nivel;

    @Column(nullable = false)
    private String posicao; // Ex: A1, B2, C3
}
