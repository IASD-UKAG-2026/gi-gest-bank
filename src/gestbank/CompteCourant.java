
package gestbank;

import java.util.Date;

//Implementation de l'heritage
public class CompteCourant extends Compte{
  
//Declaration de l'attribut de la classe
  private double decouvert;
  
    @Override
    public void retirer(double montant) {
        if(this.solde <= this.decouvert){
            // déclenchement d'une exception
            throw new RuntimeException("Désolé votre solde est insuffisant !");
        }
       // Retrait possible 
       // Instanciation de la classe Retrait
       Retrait  r = new Retrait(listoperation.size() + 1, new Date(), montant);
       // Ajout de l'operation dans ma liste
       listoperation.add(r);
       // mise a jour du solde 
       solde -= montant;

    }

    @Override
    public void updatesolde() {
        // Pas besoin de redefinir cette methode selon l'enoncé
    }
    //declaration du constructeur par defaut

    public CompteCourant() {
        
    }
//declaration du constructeur avec parametre
    public CompteCourant(int code, double solde, String nom,double decouvert) {
        super(code, solde, nom);//Appel les informations de classes parent ou mere
        this.decouvert = decouvert;
        if(this.solde == 0){
            this.solde = decouvert;
        }else {
            this.solde = solde;
        }
    }
}
