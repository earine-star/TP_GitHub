/* TP Pressing TP5
 * BOURHIS--LEZIER Earine
 * DE PASTORS Angelle
 * Groupe TD DB
 * Novembre 2026
 */
package tppressing;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Etablissement {

    private String nom;
    private int nbreClients = 0;
    private int nbreDepots;
    private static final int MAX_CLIENTS = 10;
    private static final int MAX_DEPOTS = 10;
    private Client[] tabClients = new Client[MAX_CLIENTS];
    public Depot[] tabDepots = new Depot[MAX_DEPOTS];
    public double[][] tabTarifs = {{8, 12, 14}, {4, 4.20, 4.40}, {3, 4.50, 5.25}, {5, 5, 8}};
    private static final String FICH_CLIENTS = "FichierClients.txt";
    private static final String FICH_DEPOTS = "FichierDepots.txt";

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
        if (nbreDepots < MAX_DEPOTS) {
            PrestationExpress prest = new PrestationExpress(categorie, repassage);
            double prix = prest.nettoyage(this.tabTarifs);
            return prix;
        }
        return 0.0;
    }

    public double ajouter(Client client, char categorie) {
        if (nbreDepots < MAX_DEPOTS) {
            PrestationStandard prest = new PrestationStandard(categorie);
            double prix = prest.nettoyage(this.tabTarifs);
            return prix;
        }
        return 0.0;
    }

    public double ajouter(Client client, char categorie, int typeTache) {
        if (nbreDepots < MAX_DEPOTS) {
            PrestationIntensive prest = new PrestationIntensive(categorie, typeTache);
            double prix = prest.nettoyage(this.tabTarifs);
            return prix;
        }
        return 0.0;
    }

    public void retirer() {

    }

    public void deposer() {

    }

    public void lister(LocalDate dateD) {

    }

    public void lister(String nom, String tel, LocalDate dateDeb, LocalDate dateFin) {

    }

    public void versFichierClients() throws IOException {
        FileWriter fw = new FileWriter(FICH_CLIENTS);
        for (int i = 0; i < nbreClients; i++) {
            String chaine = tabClients[i].versFichier();
            fw.write(chaine + System.lineSeparator());
        }
        fw.close();
    }
    public void depuisFichierClients() throws FileNotFoundException, IOException {
        FileReader fr = new FileReader(FICH_CLIENTS);
        BufferedReader br = new BufferedReader(fr);
        String ligne = br.readLine();
        nbreClients = 0;
        while (ligne != null) {
            String[] infos = ligne.split(" : ");
            Client cl = null;
            if (infos.length == 3) {
                cl = new Client(infos[0], infos[1], infos[2]);
            } else {
                cl = new Client(infos[0], infos[1]);
            }
            tabClients[nbreClients] = cl;
            nbreClients++;
            ligne = br.readLine();
        }
        fr.close();
    }
     public void versFichierDepots() throws IOException{
        FileWriter fw = new FileWriter(FICH_DEPOTS);
        for (int i = 0; i < nbreDepots; i++) {
            String chaine = tabDepots[i].versFichier();
            fw.write(chaine + System.lineSeparator());   //System.lineSeparator()-->passage à la ligne
        }
        fw.close();
    }
    public void depuisFichierDepots() throws FileNotFoundException, IOException {
        FileReader fr = new FileReader(FICH_DEPOTS);
        BufferedReader br = new BufferedReader(fr);   //BufferedReader --> lire ligne par ligne
        String ligne = br.readLine();  //lire une ligne
        nbreDepots = 0;
        while (ligne != null) {  //tant qu'on est pas à la fin du fichier
            String[] infos = ligne.split(" : ");//découper la ligne grâce au séparateur " : "
            int num = Integer.parseInt(infos[0]);
            LocalDateTime Datede = LocalDateTime.parse(infos[4]);
            String ligne2 = br.readLine();
            infos = ligne2.split(" : ");
            String nom = infos[0];
            String tel = infos[1];
            Client c = rechercher.infos[1];
            Depot de = null;
            
            
            double prix = Double.parseDouble(infos[3]);
            de = new Depot(infos[0], infos[1], infos[2], infos[3], infos[4]);
            tabDepots[nbreDepots] = de;
            nbreDepots++;
            ligne = br.readLine();  //renvoie null
        }
        fr.close();
    }
}
