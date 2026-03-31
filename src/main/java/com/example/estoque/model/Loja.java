package com.example.estoque.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Loja {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_LOJA")
    @SequenceGenerator(name = "SEQ_LOJA", sequenceName = "seq_loja", allocationSize = 1)
    private Long id;

    private String nome;

    private String endereco;

    @OneToOne
    private Estoque estoque;

}
