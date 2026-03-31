package com.example.estoque.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class EstoqueProduto {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_ESTOQUE_PRODUTO")
    @SequenceGenerator(name = "SEQ_ESTOQUE_PRODUTO", sequenceName = "seq_estoque_produto", allocationSize = 1)
    private Long id;

    private Integer quantidade;

    @ManyToOne
    private Produto produto;

    @ManyToOne
    private Estoque estoque;

    @OneToOne
    private Movimentacao movimentacao;
}
