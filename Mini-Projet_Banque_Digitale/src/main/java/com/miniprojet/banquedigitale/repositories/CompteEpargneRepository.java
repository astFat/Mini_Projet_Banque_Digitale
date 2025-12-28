package com.miniprojet.banquedigitale.repositories;

import com.miniprojet.banquedigitale.entites.CompteEpargne;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteEpargneRepository extends JpaRepository<CompteEpargne, String> {
}
