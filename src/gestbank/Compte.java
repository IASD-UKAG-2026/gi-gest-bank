package gestbank;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public abstract class Compte {

    // Implementation des Attributs de la classe
    protected int code;
    protected double solde;
    protected String nom;
    // Creation d'une collection de liste en Java
    protected List<Operation> listoperation = new ArrayList<>();
 
    public Compte() {
        super();
    }

    //Declaration du constructeur avec deux parametres
    public Compte(int code, double solde) {
        this.code = code;
        this.solde = solde;

    }
    //Declaration du constructeur avec trois parametres

    public Compte(int code, double solde, String nom) {
        this.code = code;
        this.solde = solde;
        this.nom = nom;
    }
//Implementation de la methode verser

    public void verser(double montant) {
        //Instanciation de la classe versement
        Versement v = new Versement(listoperation.size() + 1, new Date(), montant);
        // Ajout de l'operation dans ma liste 
        listoperation.add(v);
        // mise ajour du solde
        solde += montant;
    }
    //Implementation de la methode Abstraite Rétiré

    public abstract void retirer(double montant);

    //Implementation de la methode virement
    public void virement(double montant, Compte c1, Compte c2) {
        c1.retirer(montant);
        c2.verser(montant);

    }

    //l'implementation de la methode consultation
    public double consultation() {

        return this.solde;
    }

    //declaration de la methode Update solde
    public abstract void updatesolde();

    //Implementation de la methode liste operation
    public List<Operation> listeoperations() {
        return listoperation;
    }

    //Implementation de la methode total versement
    public double totalversement() {

        double somme = 0;
        //Parcours de liste des operations

        for (Operation op : listoperation) {
            // recuperation des versements
            //Si je veux faire la comparation de deux Objets on utilse l'operateur instanceof
            if (op instanceof Versement) {
                somme += op.getMontant();

            }
        }
        return somme;
    }
    
    // Implementation de la methode Total retrait
    
     public double totalretrait() {

        double somme = 0;
        //Parcours de liste des operations

        for (Operation op : listoperation) {
            // recuperation des versements
            //Si je veux faire la comparation de deux Objets on utilse l'operateur instanceof
            if (op instanceof Retrait) {
                somme += op.getMontant();

            }
        }
        return somme;
    }
    

}
