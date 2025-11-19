package com.julio.trabalhodevbackend.repository;

import com.julio.trabalhodevbackend.entity.Cheque;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChequeRepository extends JpaRepository<Cheque, Long> {
}
