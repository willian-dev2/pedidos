package com.vinicius.pedidos.infrastructure.repository;

import com.vinicius.pedidos.infrastructure.entity.Produtos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutosRepository extends JpaRepository<Produtos, Long> {
}
