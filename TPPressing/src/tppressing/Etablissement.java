/* TP Pressing TP5
 * BOURHIS--LEZIER Earine
 * DE PASTORS Angelle
 * Groupe TD DB
 * Novembre 2026
 */
package tppressing;

public class Etablissement {
    private String nom;
    private int nbreClients = 0;
    private int nbreDepots;
    private Client[] tabClients=new Client[MAX_CLIENTS];
    private Depot[] tabDepots=new Depot[MAX_DEPOTS];
    private double[][] tabTarifs;
    private static final int MAX_CLIENTS = 10;
    private static final int MAX_DEPOTS=10;
    
    public Etablissement(String nom,double[][] tabTarifs){
        this.nom=nom;
        this.tabTarifs=tabTarifs;
    }
    public void afficher(){
        System.out.println("|NOM DE L'ETABLISSEMENT| : "+nom);
        System.out.println("Nombre de clients : "+nbreClients+",nombre de dépots : "+nbreDepots);
    }
    public Client ajouter(String nom,String tel){
        if(nbreClients < tabClients.length){
            Client clientAjoute = new Client(nom,tel);
            tabClients[nbreClients]=clientAjoute;
            nbreClients=nbreClients + 1;
            return clientAjoute;
        }else{
            System.out.println("Plus de place disponible dans cet etablissement.");
            return null;
        }
    }
    public Client ajouter(String nom,String tel,String email){
        if(nbreClients < tabClients.length){
            Client clientAjoute = new Client(nom,tel,email);
            tabClients[nbreClients]=clientAjoute;
            nbreClients+=1;
            int i=nbreClients-1;
            while(i>=0 && clientAjoute.placerApres(tabClients[i])== false){
                tabClients[i+1]=tabClients[i];
                tabClients[i]=clientAjoute;
                i--;
            }
            return clientAjoute;
        }else{
            System.out.println("Plus de place disponible dans cet etablissement.");
            return null;
        }
    }
    public Client rechercher(String nom,String tel){
        for(int i=0;i<nbreClients;i++){
            Client recherche = tabClients[i];
            if()
            
        }else{
            System.out.println("Client introuvable.");
            return null;
        }
        
    }
    public double ajouter(Client client, char categorie, boolean repassage){
        
    }
    public double ajouter(Client client, char categorie){
        
    }
    public double ajouter(Client client, char categorie, int typeTache){
        
    }
}

