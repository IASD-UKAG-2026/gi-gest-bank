
package gestbank;

import java.util.Date;


public class Operation {
    private int numop;
    private Date dateop;
    private double montant;

    public Operation() {
        super();
    }

    public Operation(int numop, Date dateop, double montant) {
        this.numop = numop;
        this.dateop = dateop;
        this.montant = montant;
        //on utilise this pour faire la difference entre les arguments du constructeur et les attributs de la classe
    }

    public int getNumop() {
        return numop;
    }

    public Date getDateop() {
        return dateop;
    }

    public double getMontant() {
        return montant;
    }

    public void setNumop(int numop) {
        this.numop = numop;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public void setDateop(Date dateop) {
        this.dateop = dateop;
    }
    
     
    
}
