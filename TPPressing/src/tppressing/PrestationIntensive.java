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
public class PrestationIntensive extends PrestationStandard {

    private int typeTache;
    static final double[] MAJORATIONS = {1.1, 1.2, 1.3, 1.4}; // 1.1 correspond à une majoration de 10% etc

    public PrestationIntensive(char categorie, int typeTache) {
        super(categorie);
        this.typeTache = typeTache;
    }

    public String toString() {
        return ("categorie: " + categorie + " | typeTache: " + typeTache);
    }

    private double CoefficientMajoration() {
        int indice = this.typeTache - 1; // pour que ca corresponde à l'indice du tableau des majorations
        if (indice >= 0 && indice < MAJORATIONS.length) {
            return MAJORATIONS[indice];
        }
        return 1.0; // valeur de default
    }

    public double lavage(double[][] tabTarifs) {
        return super.lavage(tabTarifs) * CoefficientMajoration(); //reprends le resultat de lavage() de Prestation et le multiplie par le coef de majoration en fonction du type de tache
    }

    public double detachage(double[][] tabTarifs) {
        return super.detachage(tabTarifs) * CoefficientMajoration();
    }

    public String versFichier() {
        return super.versFichier() + " : " + typeTache;
    }
}
