/* TP Pressing TP5
 * BOURHIS--LEZIER Earine
 * DE PASTORS Angelle
 * Groupe TD DB
 * Novembre 2026
 */
package tppressing;

public class TPPressing {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Client c1,c2;
        c1=new Client("ABC","0708091011");
        System.out.println("1er client : "+c1);
        c2=new Client("CBA","0709101112","CBA@epfedu.fr");
        System.out.println("2e client : "+c2);
        
        Etablissement etab;
        double[][]tab={{8,4,3,5},{12,4.20,4.50,5},{14,4.40,5.25,8}};
        etab = new Etablissement("EPF",tab);
        etab.ajouter("LMNOP","0606070708","LMNOP@epfedu.fr");
    }
    
}
