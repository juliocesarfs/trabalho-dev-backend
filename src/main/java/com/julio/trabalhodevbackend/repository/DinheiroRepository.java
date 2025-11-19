package com.julio.trabalhodevbackend.repository;

import com.julio.trabalhodevbackend.entity.Dinheiro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DinheiroRepository extends JpaRepository<Dinheiro, Long> {
}
