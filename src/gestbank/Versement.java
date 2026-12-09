
package gestbank;

// le mot cle extends permet de pointé sur la classe mere en creant le lien d'heritage

import java.util.Date;

public class Versement extends Operation{

    //declaration du constructeur
    public Versement() {
        super();
    }
    
    // declaration du constructeur avec parametre
    public Versement(int numop, Date dateop, double montant) {
        //appel des informations depuis la classe mère
        super(numop,dateop, montant); // ici l'utilisattion du mot clé super est obligatoire
                
                }
    
}
