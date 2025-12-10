package com.julio.trabalhodevbackend.repository;

import com.julio.trabalhodevbackend.entity.Conta;
import com.julio.trabalhodevbackend.entity.Mesa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ContaRepository extends JpaRepository<Conta, Long> {
    boolean existsByMesaAndPagamentoIsNull(Mesa mesa);
    Optional<Conta> findByMesaAndPagamentoIsNull(Mesa mesa);
}
