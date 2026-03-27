package com.vinicius.pedidos.infrastructure.entity;

import com.vinicius.pedidos.infrastructure.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "pedidos")
public class Papel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "Id usuario", referencedColumnName = "id")
    private Usuario usuario;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;   // -> Enum = (criado, pago, confirmado, pronto) status do pedido

    @Column(name = "total", length = 200)
    private Long total;    // -> valor total do pedido
    @Column(name = "número de série", length = 200)
    private Long CreatedAt;    // -> data e hora que o pedido foi criado


    @OneToMany(mappedBy = "Papel/Pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItensPapel> itensPapels;

}
