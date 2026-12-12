/* Earine BOURHIS LEZIER, Angelle DE PASTORS
 * Groupe D
 * L'objectif du TP est d'écrire un programme permettant de gérer les activités d'un pressing. 
 * 17/11/26
 */
package tppressing;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.util.Scanner;

/**
 *
 * @author USER
 */
public class TPPressing {

    public static LocalDate lireDate(Scanner sc) { // methode pour demander une date au client
        System.out.println("Annee : ");
        int annee = sc.nextInt();
        System.out.println("Mois (1-12) : ");
        int mois = sc.nextInt();
        System.out.println("Jour (1-31) : ");
        int jour = sc.nextInt();
        
        return LocalDate.of(annee, mois, jour);
    }

    public static void main(String[] args) throws IOException {

        double[][] tab = {{8, 12, 14}, {4, 4.20, 4.40}, {3, 4.50, 5.25}, {5, 5, 8}};
        Etablissement etab = new Etablissement("EPF", tab);
        // Ajouts de clients et de depots pour tester le code plus rapidement
        Client c1 = etab.ajouter("chien", "0701010101");
        Client c2 = etab.ajouter("chat", "0702020202", "chat@epfedu.fr");
        System.out.println(c1);
        System.out.println(c2);
        etab.ajouter(c1, 'A', true); // ajout d'une prestation express
        etab.ajouter(c1, 'B'); // ajout d'une prestation standard
        etab.ajouter(c2, 'C', 1); // ajout d'une prestation intensive
        etab.versFichierClients();
        etab.versFicherDepots();
        //on recupere les donnees des fichiers
        etab.depuisFichierClients();
        etab.depuisFichierDepots();
        
        
        etab.afficher();
        boolean continuer = true;
        while (continuer = true) {
            
            System.out.println("");
            System.out.println("| MENU |");
            System.out.println("1 : Deposer vos vetements");
            System.out.println("2 : Retirer vos vetements");
            System.out.println("3 : Liste de tous les depots d'une journee");
            System.out.println("4 : Liste de tous les depots effectues par un client entre 2 dates");
            System.out.println("5 : Afficher les tarifs et le nombre de places disponibles");
            System.out.println("6 : Partir");
            Scanner sc = new Scanner(System.in);
            System.out.println("Choisir une action (1-6) :");
            int choix = sc.nextInt();
            if (choix == 1) {
                etab.deposer();
            }
            if (choix == 2) {
                etab.retirer();
            }
            if (choix == 3) {
                System.out.println("Date a consulter :");
                LocalDate date = lireDate(sc);
                etab.lister(date);
            }
            if (choix == 4) {
                System.out.println("Nom du client : ");
                String nom = sc.nextLine();
                System.out.println("Telephone du client : ");
                String tel = sc.nextLine();
                System.out.println("Date de debut : ");
                LocalDate dateDeb = lireDate(sc);
                System.out.println("Date de fin : ");
                LocalDate dateFin = lireDate(sc);
                etab.lister(nom, tel, dateDeb, dateFin);
            }
            if (choix == 5) {
                etab.afficher();
            }
            if (choix == 6) {
                break;
            }
        }

        etab.versFichierClients();
        etab.versFicherDepots();

    }
}
