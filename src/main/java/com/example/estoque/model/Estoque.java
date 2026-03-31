package com.example.estoque.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Estoque {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_ESTOQUE")
    @SequenceGenerator(name = "SEQ_ESTOQUE", sequenceName = "seq_estoque", allocationSize = 1)
    private Long id;

    private String descricao;

    private Integer capacidade;

    private String localizacao;
}
