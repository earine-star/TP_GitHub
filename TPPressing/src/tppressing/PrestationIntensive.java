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
    private double CoefficientMajoration() {
        int indice = this.typeTache-1;
        if (indice >= 0 && indice < MAJORATIONS.length) {
            return MAJORATIONS[indice];
        }
        return 1.0;
    }
    public double lavage(double[][] tabTarifs) {
        return super.lavage(tabTarifs)*CoefficientMajoration();
    }
    public double detachage(double[][] tabTarifs) {
        return super.detachage(tabTarifs)*CoefficientMajoration();
    }
}
