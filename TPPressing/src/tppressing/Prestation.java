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
    public String toString(){
        return ("categorie : "+categorie);
    }
    public double lavage(double[][] tabTarifs){
        
    }
    public double sechage(double[][]tabTarifs){
        
    }
    public double detachage(double[][]tabTarifs){
        
    }
    public double nettoyage(double[][]tabTarifs){
        
    }
}
