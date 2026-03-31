package com.example.estoque.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Data
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_PRODUTO")
    @SequenceGenerator(name = "SEQ_PRODUTO", sequenceName = "seq_produto", allocationSize = 1)
    private Long id;

    private String nome;

    private String descricao;

    private BigDecimal precoCusto;

    private BigDecimal precoVenda;

}
