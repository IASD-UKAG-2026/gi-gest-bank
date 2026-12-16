package gestbank;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GestBank {

    // Déclaration d'une liste sur la classe Compte
    protected static List<Compte> listcompte = new ArrayList<>();

    public static void main(String[] args) {
        // Déclaration des variables globales
        double solde = 0;
        double montant = 0;
        int choix = 0;
        // instanciation de la classe Scanner 
        Scanner clavier = new Scanner(System.in);
        // Déclaration de la boucle do while 
        do {
            System.out.println("************************************************");
            System.out.println("********* CREATION ET GESTION DE COMPTE *********");
            System.out.println("1- Créer un compte");
            System.out.println("2- Effectuer un versement");
            System.out.println("3- Effectuer un retrait");
            System.out.println("4- Consulter votre solde");
            System.out.println("5- Effectuer un virement");
            System.out.println("6- Effectuer une mise à jour tenant compte des intérêts");
            System.out.println("7- Afficher la liste des comptes");
            System.out.println("8- Consulter la liste des opérations");
            System.out.println("9- Consulter le total des versements");
            System.out.println("10- Consulter le total des retraits");
            System.out.println("11- Quitter le programme...");
            System.out.println("**************** FIN MENU ********************");
            System.out.print("Veuillez saisir votre choix : ");
            choix = clavier.nextInt();
            // Selon le choix 
            switch (choix) {
                case 1: {
                    System.out.println("******** CREATION DE COMPTE *********");
                    System.out.println("1. Compte courant");
                    System.out.println("2. Compte épargne");
                    System.out.println("Faites votre choix : ");
                    choix = clavier.nextInt();
                    // Selon le choix
                    switch (choix) {
                        case 1: {
                            System.out.println("******** COMPTE COURANT *********");
                            System.out.println("Votre nom : ");
                            String nom = clavier.next();
                            System.out.println("Votre code : ");
                            int code = clavier.nextInt();
                            System.out.println("Donner un découvert >= 100 000gnf : ");
                            double decouvert = clavier.nextDouble();
                            while (decouvert < 100000) {
                                System.out.println("Le découvert doit être supérieur ou égal à 100 000gnf. Veuillez réessayer : ");
                                decouvert = clavier.nextDouble();
                            }
                            // Création d'un compte courant : Pour cela on doit instancier la classe compte courant
                            Compte cc = new CompteCourant(code, solde, nom, decouvert);
                            // Ajout du compte créer dans la liste de compte
                            listcompte.add(cc);
                            System.out.println("Compte courant a été créé avec succès !");
                            break;
                        }
                        case 2: {
                            System.out.println("******** COMPTE EPARGNE *********");
                            System.out.println("Votre nom : ");
                            String nom = clavier.next();
                            System.out.println("Votre code : ");
                            int code = clavier.nextInt();
                            do {
                                System.out.println("Donner un solde >= 0 : ");
                                solde = clavier.nextDouble();
                            } while (solde < 0);
                            // Création  de compte épargne : Pour cela on doit instancier la classe compte épargne
                            Compte ce = new CompteEpargne(code, solde, nom, 2.0);
                            // Ajout du compte créer dans la liste de compte
                            listcompte.add(ce);
                            System.out.println("Compte épargne a été créé avec succès !");
                            break;
                        }
                        default: {
                            throw new IllegalArgumentException("Choix incorrect ! " + choix);
                        }
                    }
                    break;
                }
                case 2: {
                    System.out.println("******** EFFECTUER UN VERSEMENT *********");
                    System.out.println("Entrer le montant à verser : ");
                    montant = clavier.nextDouble();
                    System.out.println("Entrer le code du compte : ");
                    int code = clavier.nextInt();
                    // Verification de l'existence des comptes
                    for (Compte c : listcompte) {
                        if (c.code == code) {
                            c.verser(montant);
                            System.out.println("Le montant verser est : " + montant);
                            System.out.println("Le solde de votre compte est : " + c.consultation());
                        }
                    }
                    break;
                }
                case 3: {
                    System.out.println("************* EFFECTUER UN RETRAIT *************");
                    System.out.println("Entrer le montant à retirer : ");
                    montant = clavier.nextDouble();
                    System.out.println("Entrer le code du compte : ");
                    int code = clavier.nextInt();
                    // Verification de l'existence des comptes
                    for (Compte c : listcompte) {
                        if (c.code == code) {
                            c.retirer(montant);
                            System.out.println("Le montant retirer est : " + montant);
                            System.out.println("Le solde de votre compte est : " + c.consultation());
                        }
                    }
                    break;
                }
                case 4: {
                    System.out.println("************* CONSULTER LE SOLDE *************");
                    System.out.println("Entrer le code du compte : ");
                    int code = clavier.nextInt();
                    double affichage = 0;
                    // Verification de l'existence des comptes
                    for (Compte c : listcompte) {
                        if (c.code == code) {
                            affichage = c.consultation();
                        }
                    }
                    System.out.println("Le solde de votre compte est : " + affichage);
                    break;
                }
                case 5: {
                    System.out.println("************* EFFECTUER UN VIREMENT *************");
                    System.out.println("Entrer le montant à virer : ");
                    montant = clavier.nextDouble();
                    System.out.println("Entrer le code du compte à débiter : ");
                    int codeDebiter = clavier.nextInt();
                    System.out.println("Entrer le code du compte à créditer : ");
                    int codeCrediter = clavier.nextInt();
                    // Verification de l'existence des deux comptes
                    Compte c1 = null;
                    Compte c2 = null;
                    for (Compte c : listcompte) {
                        if (c.code == codeDebiter) {
                            c1 = c;
                        }
                        if (c.code == codeCrediter) {
                            c2 = c;
                        }
                    }
                    if (c1 != null && c2 != null) {
                        c1.virement(montant, c1, c2);
                        System.out.println("Le virement de " + montant + " a été effectué avec succès !");
                    }
                    System.out.println("Le solde du compte débité est : " + c1.consultation());
                    break;
                }
                case 6: {
                    System.out.println("************* EFFECTUER UNE MISE A JOUR *************");
                    System.out.println("Entrer le code du compte : ");
                    int code = clavier.nextInt();
                    // Verification de l'existence du compte
                    for (Compte c : listcompte) {
                        if (c.code == code) {
                            c.updatesolde();
                            System.out.println("Mise à jour effectuée avec succès");
                        }
                    }
                    break;
                }
                case 7: {
                    System.out.println("************* AFFICHER LA LISTE DES COMPTES *************");
                    System.out.println("Code    Solde   Nom");
                    // Parcours de la liste
                    for (Compte c : listcompte) {
                        System.out.println(c.code + "    " + c.solde + "     " + c.nom);
                        System.out.println("-----------------------------------------------");
                    }
                    break;
                }
                case 8: {
                    System.out.println("************* CONSULTER LA LISTE DES OPERATIONS *************");
                    System.out.println("Entrer le code du compte : ");
                    int code = clavier.nextInt();
                    System.out.println("Type de operation    Date operation    Montant");
                    // Parcours de la liste
                    for (Compte c : listcompte) {
                        if (c.code == code) {
                            for (Operation op : c.listeoperations()) {
                                System.out.println(op.getType() + " " + op.getNumop() + "    " + op.getDateop() + "    " + op.getMontant());
                                System.out.println("-------------------------------------------------------------------");
                            }
                        }
                    }
                    break;
                }
                case 9: {
                    System.out.println("************* CONSULTER LE TOTAL DES VERSEMENTS *************");
                    System.out.println("Entrer le code du compte : ");
                    int code = clavier.nextInt();
                    // Parcours de la liste 
                    for (Compte c : listcompte) {
                        if (c.code == code) {
                            System.out.println("Le montant total des versements est : " + c.totalversement());
                        }
                    }
                    break;
                }
                case 10: {
                    System.out.println("************* CONSULTER LE TOTAL DES RETRAITS *************");
                    System.out.println("Entrer le code du compte : ");
                    int code = clavier.nextInt();
                    // Parcours de la liste
                    for (Compte c : listcompte) {
                        if (c.code == code) {
                            System.out.println("Le montant total des retraits est : " + c.totalretrait());
                        }
                    }
                    break;
                }
                case 11: {
                    System.out.println("************* FIN DE PROGRAMME ! *************");
                    System.exit(0);
                    break;
                }
            }
        } while (choix != 11);
    }
}
