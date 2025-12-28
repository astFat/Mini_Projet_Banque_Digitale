package com.miniprojet.banquedigitale.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.*;

@Entity
@DiscriminatorValue("COURANT")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CompteCourant extends CompteBancaire {

    private double decouvert;
}
