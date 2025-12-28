package com.miniprojet.banquedigitale.entites;


import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.*;

@Entity
@DiscriminatorValue("CE")
@Data @NoArgsConstructor @AllArgsConstructor
public class CompteEpargne extends CompteBancaire {
    private double tauxInteret;
}

