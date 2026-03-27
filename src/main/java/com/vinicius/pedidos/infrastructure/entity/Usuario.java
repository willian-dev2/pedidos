package com.vinicius.pedidos.infrastructure.entity;

import com.vinicius.pedidos.infrastructure.enums.UserRole;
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
@Table(name = "usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "usuario", length = 200)
    private String usuario;
    @Column(name = "email", length = 200, nullable = false, unique = true) // faz o campo obrigatório e email único)
    private String email;
    @Column(name = "senha")
    private String password;

    @Enumerated(EnumType.STRING)  // salva o nome do Enum no banco / persistido como String
    private UserRole role;   // -> Enum (client or Admin)

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Papel> papels;

}
