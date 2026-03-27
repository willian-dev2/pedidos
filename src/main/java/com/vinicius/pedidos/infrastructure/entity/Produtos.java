package com.vinicius.pedidos.infrastructure.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "produtos")
public class Produtos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "produto", length = 200)
    private String produto;
    @Column(name = "preço", length = 200)
    private Long price;
    @Column(name = "estoque", length = 200)
    private Long Stock;
    @Column(name = "número de série", length = 200, nullable = false, unique = true)
    private Long serialNumber;

}
