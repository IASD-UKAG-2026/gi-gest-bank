
package gestbank;

import java.util.Date;

public class CompteEpargne extends Compte {
    
    //Declaration de l'attribut de la classe
    private double taux_interet;

    // Declaration du constructeur par defaut
    public CompteEpargne() {
    }

    // Declaration du constructeur avec parametre
    public CompteEpargne(int code, double solde, String nom,double taux_interet) {
        super(code, solde, nom); //Appel les informations depuis la classe mère 
        this.taux_interet = taux_interet;
    }

    @Override 
    public void retirer(double montant) {
        if(this.solde < montant){
            // déclenchement d'une exception
            throw new RuntimeException("Désolé votre solde est insuffisant !");
        }
        // Retrait possible
        Retrait r = new Retrait(listoperation.size() + 1, new Date(), montant);
        // Ajout de l'operation dans ma liste
        listoperation.add(r);
        // mise a jour du solde
        solde -= montant;
    }

    @Override
    public void updatesolde() {
        solde = solde * (1 + taux_interet / 100);
    }

}
