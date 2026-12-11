/* TP Pressing TP5
 * BOURHIS--LEZIER Earine
 * DE PASTORS Angelle
 * Groupe TD DB
 * Novembre 2026
 */
package tppressing;

public class PrestationIntensive extends PrestationStandard{
    private int typeTache;
    static final double[] MAJORATIONS ={1.1,1.2,1.3,1.4};
    
    public PrestationIntensive(char categorie,int typeTache){
        super(categorie);
        this.typeTache=typeTache;
    }
    public String toString(){
        return ("categorie : "+categorie);
    }
    public double detachage(double[][]tabTarifs){
        System.out.println("|TARIFS DETACHAGE|");
    }
}
