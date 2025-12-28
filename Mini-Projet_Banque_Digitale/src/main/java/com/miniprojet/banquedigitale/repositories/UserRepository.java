package com.miniprojet.banquedigitale.repositories;

import com.miniprojet.banquedigitale.entites.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}
