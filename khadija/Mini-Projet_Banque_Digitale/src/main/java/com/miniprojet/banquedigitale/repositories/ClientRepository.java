package com.miniprojet.banquedigitale.repositories;

import com.miniprojet.banquedigitale.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}