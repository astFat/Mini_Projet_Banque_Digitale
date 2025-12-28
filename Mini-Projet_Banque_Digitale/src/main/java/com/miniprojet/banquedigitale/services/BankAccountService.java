package com.miniprojet.banquedigitale.services;

import com.miniprojet.banquedigitale.entites.*;

import java.util.List;

public interface BankAccountService {

    Client saveClient(Client client);

    CompteCourant saveCompteCourant(double soldeInit, double decouvert, Long clientId);

    CompteEpargne saveCompteEpargne(double soldeInit, double tauxInteret, Long clientId);

    CompteBancaire getCompte(String id);

    void debit(String idCompte, double montant, String description) throws Exception;

    void credit(String idCompte, double montant, String description);

    void virement(String idCompteSource, String idCompteDestination, double montant) throws Exception;

    List<Operation> historique(String idCompte);
}

