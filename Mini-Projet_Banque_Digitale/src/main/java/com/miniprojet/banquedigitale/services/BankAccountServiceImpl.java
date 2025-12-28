package com.miniprojet.banquedigitale.services;

import com.miniprojet.banquedigitale.entites.Client;
import com.miniprojet.banquedigitale.entites.CompteBancaire;
import com.miniprojet.banquedigitale.entites.CompteCourant;
import com.miniprojet.banquedigitale.entites.CompteEpargne;
import com.miniprojet.banquedigitale.entites.Operation;
import com.miniprojet.banquedigitale.enums.TypeOp;
import com.miniprojet.banquedigitale.repositories.ClientRepository;
import com.miniprojet.banquedigitale.repositories.CompteBancaireRepository;
import com.miniprojet.banquedigitale.repositories.CompteCourantRepository;
import com.miniprojet.banquedigitale.repositories.CompteEpargneRepository;
import com.miniprojet.banquedigitale.repositories.OperationRepository;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
@AllArgsConstructor
public class BankAccountServiceImpl implements BankAccountService {

    private final ClientRepository clientRepository;
    private final CompteBancaireRepository compteBancaireRepository;
    private final CompteCourantRepository compteCourantRepository;
    private final CompteEpargneRepository compteEpargneRepository;
    private final OperationRepository operationRepository;

    @Override
    public Client saveClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public CompteCourant saveCompteCourant(double soldeInit, double decouvert, Long clientId) {
        Client client = (Client) clientRepository.findById(clientId).orElseThrow();
        CompteCourant compte = new CompteCourant();
        compte.setId(UUID.randomUUID().toString());
        compte.setClient(client);
        compte.setSolde(soldeInit);
        compte.setDecouvert(decouvert);
        compte.setDateCreation(new Date());
        compte.setDevise("MAD");

        return compteCourantRepository.save(compte);
    }

    @Override
    public CompteEpargne saveCompteEpargne(double soldeInit, double tauxInteret, Long clientId) {
        Client client = (Client) clientRepository.findById(clientId).orElseThrow();
        CompteEpargne compte = new CompteEpargne();
        compte.setId(UUID.randomUUID().toString());
        compte.setClient(client);
        compte.setSolde(soldeInit);
        compte.setTauxInteret(tauxInteret);
        compte.setDateCreation(new Date());
        compte.setDevise("MAD");

        return compteEpargneRepository.save(compte);
    }

    @Override
    public CompteBancaire getCompte(String id) {
        return compteBancaireRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Compte introuvable"));
    }

    @Override
    public void debit(String idCompte, double montant, String description) throws Exception {
        CompteBancaire compte = getCompte(idCompte);

        if (compte instanceof CompteCourant cc) {
            if (compte.getSolde() + cc.getDecouvert() < montant)
                throw new Exception("Solde insuffisant");
        } else {
            if (compte.getSolde() < montant)
                throw new Exception("Solde insuffisant");
        }

        Operation op = new Operation();
        op.setType(TypeOp.DEBIT);
        op.setDateOp(new Date());
        op.setMontant(montant);
        op.setCompte(compte);
        operationRepository.save(op);

        compte.setSolde(compte.getSolde() - montant);
        compteBancaireRepository.save(compte);
    }

    @Override
    public void credit(String idCompte, double montant, String description) {
        CompteBancaire compte = getCompte(idCompte);

        Operation op = new Operation();
        op.setType(TypeOp.CREDIT);
        op.setDateOp(new Date());
        op.setMontant(montant);
        op.setCompte(compte);
        operationRepository.save(op);

        compte.setSolde(compte.getSolde() + montant);
        compteBancaireRepository.save(compte);
    }

    @Override
    public void virement(String idSource, String idDest, double montant) throws Exception {
        debit(idSource, montant, "Virement vers " + idDest);
        credit(idDest, montant, "Virement depuis " + idSource);
    }

    @Override
    public List<Operation> historique(String idCompte) {
        CompteBancaire compte = getCompte(idCompte);
        return compte.getOperations();
    }
}
