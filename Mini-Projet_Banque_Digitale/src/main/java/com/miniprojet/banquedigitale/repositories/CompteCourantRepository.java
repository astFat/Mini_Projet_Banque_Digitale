package com.miniprojet.banquedigitale.repositories;

import com.miniprojet.banquedigitale.entites.CompteCourant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteCourantRepository extends JpaRepository<CompteCourant, String> {
}
