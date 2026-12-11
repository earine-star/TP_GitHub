/* TP Pressing TP5
 * BOURHIS--LEZIER Earine
 * DE PASTORS Angelle
 * Groupe TD DB
 * Novembre 2026
 */
package tppressing;

public class PrestationStandard extends Prestation{
    
    public PrestationStandard(char categorie){
        super(categorie);
    }
    public String toString(){
        return ("categorie : "+categorie);
    }
    public double detachage(double[][] tabTarifs){
        return tabTarifs[2][IndiceCategorie()];
    }
    public double nettoyage(double[][] tabTarifs) {
        return detachage(tabTarifs)+lavage(tabTarifs)+sechage(tabTarifs)+tabTarifs[3][IndiceCategorie()];
    }
}
