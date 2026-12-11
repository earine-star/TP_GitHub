/* TP Pressing TP5
 * BOURHIS--LEZIER Earine
 * DE PASTORS Angelle
 * Groupe TD DB
 * Novembre 2026
 */
package tppressing;

public class Etablissement {
    private String nom;
    private int nbreClients;
    private int nbreDepots;
    private Client[] tabClients;
    private Depot[] tabDepots;
    private double[][] tabTarifs;
    private static final int MAX_CLIENTS;
    private static final int MAX_DEPOTS;
    
    public Etablissement(String nom,double[][] tabTarifs){
        this.nom=nom;
        this.tabTarifs=tabTarifs;
    }
    public void afficher(){
        System.out.println("|NOM DE L'ETABLISSEMENT| : "+nom);
        System.out.println("Nombre de clients : "+nbreClients+",nombre de dépots : "+nbreDepots);
    }
    public Client ajouter(String nom,String tel){
        
    }
    public Client ajouter(String nom,String tel,String email){
        
    }
    public Client rechercher(String nom,String tel){
        return null;
    }
    public double ajouter(Client client, char categorie, boolean repassage){
        
    }
    public double ajouter(Client client, char categorie){
        
    }
    public double ajouter(Client client, char categorie, int typeTache){
        
    }
}

