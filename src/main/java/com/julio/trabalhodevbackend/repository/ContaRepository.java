package com.julio.trabalhodevbackend.repository;

import com.julio.trabalhodevbackend.entity.Conta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContaRepository extends JpaRepository<Conta, Long> {
}
