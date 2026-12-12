/* Earine BOURHIS LEZIER, Angelle DE PASTORS
 * Groupe D
 * L'objectif du TP est d'écrire un programme permettant de gérer les activités d'un pressing. 
 * 17/11/26
 */
package tppressing;

/**
 *
 * @author USER
 */
public class Client {

    private String nom;
    private String tel;
    private String email;

    public Client(String nom, String tel) {
        this.nom = nom;
        this.tel = tel;
    }

    public Client(String nom, String tel, String email) {
        this.nom = nom;
        this.tel = tel;
        this.email = email;
    }

    public String toString() {
        return ("nom: " + nom + ", tel: " + tel + ", email: " + email);
    }

    public boolean placerApres(Client autre) {
        return this.nom.compareTo(autre.nom) > 0;
    }

    public boolean EstcequecestMoi(String nom, String tel) {
        return this.nom.equals(nom) && this.tel.equals(tel);
    }

    public String versFichier() {
        if (email != null) {
            return nom + " : " + tel + " : " + email;
        }
        return nom + " : " + tel + " : ";
    }

    public String identifiant() {
        return nom + " : " + tel;
    }
}
