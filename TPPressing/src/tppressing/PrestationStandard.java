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
public class PrestationStandard extends Prestation {

    public PrestationStandard(char categorie) {
        super(categorie);
    }

    public String toString() {
        return ("categorie :" + categorie);
    }

    public double detachage(double[][] tabTarifs) {
        return tabTarifs[2][IndiceCategorie()];
    }

    public double nettoyage(double[][] tabTarifs) {
        return detachage(tabTarifs) + lavage(tabTarifs) + sechage(tabTarifs) + tabTarifs[3][IndiceCategorie()];
    }

    public String versFichier() {
        return "" + categorie;
    }
}
