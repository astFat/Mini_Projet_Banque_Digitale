package com.miniprojet.banquedigitale.entites;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.*;

@Entity
@DiscriminatorValue("CC")
@Data @NoArgsConstructor @AllArgsConstructor
public class CompteCourant extends CompteBancaire {
    private double decouvert;
}

