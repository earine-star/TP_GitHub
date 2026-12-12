/* Earine BOURHIS LEZIER, Angelle DE PASTORS
 * Groupe D
 * L'objectif du TP est d'écrire un programme permettant de gérer les activités d'un pressing. 
 * 17/11/26
 */
package tppressing;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 *
 * @author USER
 */
public class Depot {

    private int num;
    public Client client;
    private Prestation prest;
    private double prix;
    public LocalDateTime dateD;
    public LocalDateTime dateR;

    public Depot(int num, Client client, Prestation prest, double prix, LocalDateTime dateD) {
        this.num = num;
        this.client = client;
        this.prest = prest;
        this.prix = prix;
        this.dateD = dateD;

    }

    public String toString() {
        return ("numero: " + num + " | client: " + client + " | prest: " + prest + " | prix: " + prix + " | dateD: " + dateD);
    }

    public boolean JourDepot(LocalDate date) {  // supprime la partie horaire pour garder que le jour
        return dateD.toLocalDate().equals(date);
    }

    public boolean estLeClient(Client c) {
        return client == c;
    }

    public boolean DansDepotEntre(LocalDate debut, LocalDate fin) {
        LocalDate d = dateD.toLocalDate();
        return !d.isBefore(debut) && !d.isAfter(fin);
    }

    public void retirer() {              // enregistre la date actuelle
        this.dateR = LocalDateTime.now();
    }

    public void DateRfichier(LocalDateTime dateR) { // réaffecte une date connue 
        this.dateR = dateR;
    }

    public String versFichier() {
        String s = num + " : " + dateD;
        if (dateR != null) {
            s += " : " + dateR;
        }
        s += System.lineSeparator() + client.identifiant();
        s += System.lineSeparator() + prest.versFichier() + " : " + prix;
        return s;
    }

}
