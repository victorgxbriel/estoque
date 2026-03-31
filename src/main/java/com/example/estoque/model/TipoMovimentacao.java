package com.example.estoque.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class TipoMovimentacao {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_TIPO_MOVIMENTACAO")
    @SequenceGenerator(name = "SEQ_TIPO_MOVIMENTACAO", sequenceName = "seq_tipo_movimentacao", allocationSize = 1)
    private Long id;

    private String nome;

    private String descricao;
}
