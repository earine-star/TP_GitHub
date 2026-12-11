/* TP Pressing TP5
 * BOURHIS--LEZIER Earine
 * DE PASTORS Angelle
 * Groupe TD DB
 * Novembre 2026
 */
package tppressing;

import java.time.LocalDateTime;

public class Depot {
    private int num;
    private Client client;
    private Prestation prest;
    private double prix;
    private LocalDateTime dateD;
    private LocalDateTime dateR;
    
    public Depot(int num, Client client, Prestation prest, double prix, LocalDateTime dateD){
        this.num=num;
        this.client=client;
        this.prest=prest;
        this.prix=prix;
        this.dateD=dateD;
    }
    public String toString(){
        return ("num : "+num+", client : "+client+", prestation : "+prest+", prix : "+prix+", joue et heure du depot : "+dateD);
    }
    public void retirer(){
        
    }
    public String versFichier(){
        return (prest+" : "+repassage+" : "+prix);
    }


}
