package com.vinicius.pedidos.infrastructure.repository;

import com.vinicius.pedidos.infrastructure.entity.ItensPapel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItensPapelRepository extends JpaRepository<ItensPapel, Long> {

}
