package com.agg.cementerio.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agg.cementerio.entities.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
    Cliente findByUser_Username(String username);
}

