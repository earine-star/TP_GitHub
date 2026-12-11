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
    private static final int MAX_CLIENTS = 10;
    private static final int MAX_DEPOTS = 10;
    private Client[] tabClients = new Client[MAX_CLIENTS];
    public Depot[] tabDepots = new Depot[MAX_DEPOTS];
    public double[][] tabTarifs={{8,12,14},{4,4.20,4.40},{3,4.50,5.25},{5,5,8}};

    public Etablissement(String nom, double[][] tabTarifs) {
        this.nom = nom;
        this.tabTarifs = tabTarifs;
    }
    public void afficher() {
        System.out.println("|NOM DE L'ETABLISSEMENT| : " + nom);
        System.out.println("Nombre de clients : " + nbreClients + ",nombre de dépots : " + nbreDepots);
    }
    public Client ajouter(String nom, String tel) {
        if (nbreClients < tabClients.length) {  //regarder si le tableau n'est pas déjà rempli
            Client clientAjoute = new Client(nom, tel);
            tabClients[nbreClients] = clientAjoute;  //met le client ajoute dans la 1ere case libre
            nbreClients = nbreClients + 1;
            int i = nbreClients - 1;
            while (i >= 0 && clientAjoute.placerApres(tabClients[i]) == false) {  //permet d'utilser la méthode publique placerApres dans la classe Client(en comparant les noms dans le tableau)
                tabClients[i + 1] = tabClients[i];
                tabClients[i] = clientAjoute;
                i--;
            }
            return clientAjoute;
        } else {   //si tabClients est rempli entièrement
            System.out.println("Plus de place disponible dans cet etablissement.");
            return null;
        }
    }
    public Client ajouter(String nom, String tel, String email) {  //pareil que ajouter(String nom,String tel) mais avec l'email
        if (nbreClients < tabClients.length) {
            Client clientAjoute = new Client(nom, tel, email);
            tabClients[nbreClients] = clientAjoute;
            nbreClients += 1;
            int i = nbreClients - 1;
            while (i >= 0 && clientAjoute.placerApres(tabClients[i]) == false) {
                tabClients[i + 1] = tabClients[i];
                tabClients[i] = clientAjoute;
                i--;
            }
            return clientAjoute;
        } else {  //si tabClients est rempli entièrement
            System.out.println("Plus de place disponible dans cet etablissement.");
            return null;
        }
    }
    public Client rechercher(String nom, String tel) {
        for (int i = 0; i < nbreClients; i++) {
            Client recherche = tabClients[i];
            if (recherche.EstcequecestMoi(nom, tel)) {  //méthode dans Client qui permet de comparer 2 clients
                return recherche;
            }
        }
        System.out.println("Client introuvable.");
        return null;
    }
    public double ajouter(Client client, char categorie, boolean repassage) {
        if (nbreDepots < MAX_DEPOTS){
            PrestationExpress prest = new PrestationExpress(categorie,repassage);
            double prix = prest.nettoyage(this.tabTarifs);
            return prix;    
        }
        return 0.0;
    }
    public double ajouter(Client client, char categorie) {
        if (nbreDepots < MAX_DEPOTS){
            PrestationStandard prest = new PrestationStandard(categorie);
            double prix = prest.nettoyage(this.tabTarifs);
            return prix;    
        }
        return 0.0;
    }
    public double ajouter(Client client, char categorie, int typeTache) {
        if (nbreDepots < MAX_DEPOTS){
            PrestationIntensive prest = new PrestationIntensive(categorie,typeTache);
            double prix = prest.nettoyage(this.tabTarifs);
            return prix;    
        }
        return 0.0;
    }
}

