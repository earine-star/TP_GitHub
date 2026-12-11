/* TP Pressing TP5
 * BOURHIS--LEZIER Earine
 * DE PASTORS Angelle
 * Groupe TD DB
 * Novembre 2026
 */
package tppressing;

public class Prestation {
    protected char categorie;
    
    public Prestation(char categorie){
        this.categorie=categorie;
    }
    public int IndiceCategorie() {
        switch (this.categorie) {
            case 'A':
                return 0;
            case 'B':
                return 1;
            case 'C':
                return 2;
            default:
                return 3;  // pour celui là je suis pas sûr mais je voulais pas mettre return 0 vu que c'est le cas A
        }
    }
    public String toString(){
        return ("categorie : "+categorie);
    }
    public double lavage(double[][] tabTarifs){
        return tabTarifs[0][IndiceCategorie()];
    }
    public double sechage(double[][]tabTarifs){
        return tabTarifs[1][IndiceCategorie()];
    }
}
