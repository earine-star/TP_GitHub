/* TP Pressing TP5
 * BOURHIS--LEZIER Earine
 * DE PASTORS Angelle
 * Groupe TD DB
 * Novembre 2026
 */
package tppressing;

public class PrestationExpress extends Prestation{
    private boolean repassage;
    
    public PrestationExpress(char categorie,boolean repassage){
        super(categorie);
        this.repassage=repassage;
    }
    public String toString(){
        return ("categorie : "+categorie+",repassage : "+repassage);
    }    
}
