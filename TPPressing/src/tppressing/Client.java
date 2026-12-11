/* TP Pressing TP5
 * BOURHIS--LEZIER Earine
 * DE PASTORS Angelle
 * Groupe TD DB
 * Novembre 2026
 */
package tppressing;

public class Client {
    private String nom;
    private String tel;
    private String email;
    
    public Client(String nom,String tel){
        this.nom=nom;
        this.tel=tel;
    }
    public Client(String nom,String tel,String email){
        this(nom,tel);
        this.email=email;
    }
    public String toString(){
        return ("nom : "+nom+", tel : "+tel+", email : " +email);
    }
    public boolean placerApres(Client autre){
        return this.nom.compareTo(autre.nom)>0;  //Formule du cours dans le chapitre 1
                                                 //Si le résultat est positif, le client"this" est placé derrière le"autre"

    }
}
