package com.example.estoque.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Movimentacao {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_MOVIMENTACAO")
    @SequenceGenerator(name = "SEQ_MOVIMENTACAO", sequenceName = "seq_movimentacao", allocationSize = 1)
    private Long id;

}
