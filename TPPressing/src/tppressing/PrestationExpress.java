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
public class PrestationExpress extends Prestation {

    private boolean repassage;

    public PrestationExpress(char categorie, boolean repassage) {
        super(categorie);
        this.repassage = repassage;
    }

    public String toString() {
        return ("categorie: " + categorie + " | repassage: " + repassage);
    }

    public double nettoyage(double[][] tabTarifs) {
        double total = lavage(tabTarifs) + sechage(tabTarifs);
        if (this.repassage == true) { // permet au client de choisir s'il veut inclure le repassage ou non
            total += tabTarifs[3][IndiceCategorie()];
        }
        return total;
    }

    public String versFichier() {
        return categorie + " : " + repassage;
    }
}
