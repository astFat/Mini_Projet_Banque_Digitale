package com.miniprojet.banquedigitale.repositories;

import com.miniprojet.banquedigitale.entites.Operation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OperationRepository extends JpaRepository<Operation, Long> {
}
