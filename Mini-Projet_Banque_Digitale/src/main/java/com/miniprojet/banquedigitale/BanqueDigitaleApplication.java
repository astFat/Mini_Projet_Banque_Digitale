package com.miniprojet.banquedigitale;

import com.miniprojet.banquedigitale.entites.Client;
import com.miniprojet.banquedigitale.entites.Role;
import com.miniprojet.banquedigitale.entites.User;
import com.miniprojet.banquedigitale.repositories.RoleRepository;
import com.miniprojet.banquedigitale.repositories.UserRepository;
import com.miniprojet.banquedigitale.services.BankAccountService;
import com.miniprojet.banquedigitale.repositories.ClientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.List;

@SpringBootApplication
public class BanqueDigitaleApplication {

    public static void main(String[] args) {
        SpringApplication.run(BanqueDigitaleApplication.class, args);
    }

    @Bean
    CommandLineRunner start(BankAccountService bankService, ClientRepository clientRepo) {
        return args -> {

            // --- Clients ---
            Client c1 = clientRepo.save(new Client(null, "Ahmed", "ahmed@gmail.com", null));
            Client c2 = clientRepo.save(new Client(null, "Sara", "sara@gmail.com", null));
            Client c3 = clientRepo.save(new Client(null, "Yassine", "yassine@gmail.com", null));

            // --- Comptes Courants ---
            var cc1 = bankService.saveCompteCourant(8000, 2000, c1.getId());
            var cc2 = bankService.saveCompteCourant(5000, 1500, c2.getId());

            // --- Comptes Épargne ---
            var ce1 = bankService.saveCompteEpargne(12000, 3.2, c1.getId());
            var ce2 = bankService.saveCompteEpargne(20000, 4.1, c3.getId());

            // --- Opérations ---
            bankService.credit(cc1.getId(), 2000, "Versement salaire");
            bankService.debit(cc1.getId(), 500, "Courses");

            bankService.virement(cc1.getId(), ce1.getId(), 1000);

            System.out.println("=== Données initialisées avec succès ===");
        };
    }

    @Bean
    CommandLineRunner initUsers(UserRepository userRepo, RoleRepository roleRepo, BCryptPasswordEncoder encoder) {
        return args -> {

            // Créer rôle admin s'il n'existe pas
            Role adminRole = roleRepo.findByRoleName("ADMIN");
            if(adminRole == null){
                adminRole = roleRepo.save(new Role(null, "ADMIN"));
            }

            // Créer utilisateur admin s'il n'existe pas
            if(userRepo.findByUsername("admin") == null){
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("1234")); // mot de passe : 1234
                admin.setRoles(List.of(adminRole));
                userRepo.save(admin);
            }

            System.out.println("Utilisateur admin créé : username=admin, password=1234");
        };
    }

}
