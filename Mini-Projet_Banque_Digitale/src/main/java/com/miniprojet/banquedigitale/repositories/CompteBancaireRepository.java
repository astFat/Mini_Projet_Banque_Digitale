package com.miniprojet.banquedigitale.repositories;

import com.miniprojet.banquedigitale.entites.CompteBancaire;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteBancaireRepository extends JpaRepository<CompteBancaire, String> {
}
