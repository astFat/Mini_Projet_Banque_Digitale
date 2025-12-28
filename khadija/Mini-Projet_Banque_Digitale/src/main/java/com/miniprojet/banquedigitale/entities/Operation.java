package com.miniprojet.banquedigitale.entities;

import com.miniprojet.banquedigitale.enums.TypeOp;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Operation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dateOp;

    private double montant;

    @Enumerated(EnumType.STRING)
    private TypeOp type;

    @ManyToOne
    private CompteBancaire compteBancaire;
}
