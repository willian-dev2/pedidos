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
@Table(name = "Itens pedidos")
public class ItensPapel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "Id pedido", referencedColumnName = "id")
    private Papel papel;

    @ManyToOne
    @JoinColumn(name = "Id produto", referencedColumnName = "id")
    private Produtos produtos;

    @Column(name = "quantidade", length = 5)
    private Long quantidade;

    @Column(name = "preço")
    private Long price;

}
