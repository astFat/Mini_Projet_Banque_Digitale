package com.miniprojet.banquedigitale.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.*;

@Entity
@DiscriminatorValue("EPARGNE")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CompteEpargne extends CompteBancaire {

    private double tauxInteret;
}
