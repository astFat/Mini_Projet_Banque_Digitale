package com.miniprojet.banquedigitale.entities;

import com.miniprojet.banquedigitale.enums.StatCompte;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
import java.util.List;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "TYPE", length = 10)
@Data
@NoArgsConstructor
@AllArgsConstructor
public abstract class CompteBancaire {
    @Id
    private Long id;

    @Temporal(TemporalType.DATE)
    private Date dateCreation;

    private double solde;

    private String devise;

    @Enumerated(EnumType.STRING)
    private StatCompte statut;

    @ManyToOne
    private Client client;

    @OneToMany(mappedBy = "compteBancaire", fetch = FetchType.LAZY)
    private List<Operation> operations;
}
