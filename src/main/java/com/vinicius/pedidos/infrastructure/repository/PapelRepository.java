package com.vinicius.pedidos.infrastructure.repository;

import com.vinicius.pedidos.infrastructure.entity.Papel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PapelRepository extends JpaRepository<Papel, Long> {

}
