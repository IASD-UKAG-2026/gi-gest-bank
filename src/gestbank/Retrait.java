
package gestbank;

import java.util.Date;


public class Retrait extends Operation{
    

    public Retrait() {
        super();
    }
    
    // declaration du constructeur avec parametre
    public Retrait(int numop, Date dateop, double montant) {
        //appel des informations depuis la classe mère
        super(numop,dateop, montant); // ici l'utilisattion du mot clé super est obligatoire
                
                }
    
    
    
}
