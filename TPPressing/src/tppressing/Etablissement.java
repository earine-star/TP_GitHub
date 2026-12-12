/* Earine BOURHIS LEZIER, Angelle DE PASTORS
 * Groupe D
 * L'objectif du TP est d'écrire un programme permettant de gérer les activités d'un pressing. 
 * 17/11/26
 */
package tppressing;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

/**
 *
 * @author USER
 */
public class Etablissement {

    private String nom;
    private int nbreClients = 0;
    private int nbreDepots = 0;
    static final int MAX_CLIENTS = 10;
    static final int MAX_DEPOTS = 10;
    private int DepotsRetires = 0;
    private Client[] tabClients = new Client[MAX_CLIENTS];
    public Depot[] tabDepots = new Depot[MAX_DEPOTS];
    private double[][] tabTarifs;
    static final String FICH_CLIENTS = "FichierClients.txt";
    static final String FICH_DEPOTS = "FichierDepots.txt";

    public Etablissement(String nom, double[][] tabTarifs) {
        this.nom = nom;
        this.tabTarifs = tabTarifs;
    }

    public void afficher() {
        System.out.println("| NOM DE L'ETABLISSEMENT : " + nom + " |");
        System.out.println("Nombre de place clients restantes: " + (MAX_CLIENTS-nbreClients) + "/" + MAX_CLIENTS);
        System.out.println("Nombre de place depots restantes: " + (MAX_DEPOTS-nbreDepots+DepotsRetires) + "/" + MAX_DEPOTS);
        System.out.println(" ");
        System.out.println("| TARIFS DE L'ETABLISSEMENT |(en euros)");
        System.out.println("A : vetements legers");
        System.out.println("B : vetements de poids moyen");
        System.out.println("C : vetements lourds ou structures");
        // affichage du tableau des tarifs en fonction des categories
        System.out.println("              A      B      C");
        System.out.print("lavage    |");
        for (int i = 0; i < 3; i++) {
            System.out.printf(" " + "%.2f", tabTarifs[0][i]); // %.2f permet d'afficher 2 decimales apres la virgule
            System.out.print(" |");
        }
        System.out.println(" ");
        System.out.print("sechage   |");
        for (int i = 0; i < 3; i++) {
            System.out.printf(" " + "%.2f", tabTarifs[1][i]);
            System.out.print(" |");
        }
        System.out.println(" ");
        System.out.print("detachage |");
        for (int i = 0; i < 3; i++) {
            System.out.printf(" " + "%.2f", tabTarifs[2][i]);
            System.out.print(" |");
        }
        System.out.println(" ");
        System.out.print("repassage |");
        for (int i = 0; i < 3; i++) {
            System.out.printf(" " + "%.2f", tabTarifs[3][i]);
            System.out.print(" |");
        }
        System.out.println(" ");
        //affichage du tableau des majorations en fonction du type de tache
        System.out.println("tableau des majorations pour la prestation intensibe (lavage et detachage) :");
        System.out.println("type de tache | majoration");
        System.out.println("sueur         | 10% ");
        System.out.println("vin           | 20% ");
        System.out.println("graisse       | 30% ");
        System.out.println("encre         | 40% ");
    }

    public Client ajouter(String nom, String tel) {
        if (nbreClients < tabClients.length) {
            Client clientAjoute = new Client(nom, tel);
            tabClients[nbreClients] = clientAjoute;

            int i = nbreClients - 1;
            while (i >= 0 && clientAjoute.placerApres(tabClients[i]) == false) {
                tabClients[i + 1] = tabClients[i];
                tabClients[i] = clientAjoute;
                i--;
            }
            nbreClients += 1;
            return clientAjoute;
        } else {
            System.out.println("Aucune place disponible dans l'etablissement");
            return null;
        }
    }

    public Client ajouter(String nom, String tel, String email) {
        if (nbreClients < tabClients.length) {
            Client clientAjoute = new Client(nom, tel, email);
            tabClients[nbreClients] = clientAjoute;

            int i = nbreClients - 1;
            while (i >= 0 && clientAjoute.placerApres(tabClients[i]) == false) {
                tabClients[i + 1] = tabClients[i];
                tabClients[i] = clientAjoute;
                i--;
            }
            nbreClients += 1;
            return clientAjoute;
        } else {
            System.out.println("Aucune place disponible dans l'etablissement");
            return null;
        }
    }

    public Client rechercher(String nom, String tel) {
        for (int i = 0; i < nbreClients; i++) {
            Client recherche = tabClients[i];
            if (recherche.EstcequecestMoi(nom, tel)) {
                return recherche;
            }
        }
        System.out.println("Client introuvable.");
        return null;
    }

    public double ajouter(Client client, char categorie, boolean repassage) { //methode ajouter pour prestation express
        if (nbreDepots < MAX_DEPOTS) {
            PrestationExpress prest = new PrestationExpress(categorie, repassage);
            double prix = prest.nettoyage(this.tabTarifs);
            int numDepot = nbreDepots + 1;
            Depot nouveauDepot = new Depot(numDepot, client, prest, prix, LocalDateTime.now());
            tabDepots[nbreDepots] = nouveauDepot;
            nbreDepots++;
            return prix;
        }
        return 0.0; //valeur de default 
    }

    public double ajouter(Client client, char categorie) { //methode ajouter pour prestation standard
        if (nbreDepots < MAX_DEPOTS) {
            PrestationStandard prest = new PrestationStandard(categorie);
            double prix = prest.nettoyage(this.tabTarifs);
            int numDepot = nbreDepots + 1;
            Depot nouveauDepot = new Depot(numDepot, client, prest, prix, LocalDateTime.now());
            tabDepots[nbreDepots] = nouveauDepot;
            nbreDepots++;
            return prix;
        }
        return 0.0;
    }

    public double ajouter(Client client, char categorie, int typeTache) {//methode ajouter pour prestation intensive
        if (nbreDepots < MAX_DEPOTS) {
            PrestationIntensive prest = new PrestationIntensive(categorie, typeTache);
            double prix = prest.nettoyage(this.tabTarifs);
            int numDepot = nbreDepots + 1;
            Depot nouveauDepot = new Depot(numDepot, client, prest, prix, LocalDateTime.now());
            tabDepots[nbreDepots] = nouveauDepot;
            nbreDepots++;
            return prix;
        }
        return 0.0;
    }

    private int lireEntier(Scanner sc, String message, int min, int max) { //methode qui permet de convertir la "demande" (en string) du client en int
        while (true) {
            System.out.print(message);
            if (sc.hasNextInt()) { // verifie si la demande du client peut etre lue comme un int
                int valeur = sc.nextInt();
                sc.nextLine();
                if (valeur >= min && valeur <= max) {
                    return valeur;
                }
                System.out.println("Veuillez entrer un nombre entre " + min + " et " + max + "."); //si le nombre choisi n'est pas entre min et max
            } else {
                sc.nextLine();
                System.out.println("Ce n'est pas un nombre valide."); //si il y a une erreur de nombre/lettre etc
            }
        }
    }

    private char lireCategorie(Scanner sc) { //methode qui permet de convertir la "demande" (en string) du client en char
        while (true) {
            System.out.print("Categorie du vetement (A, B ou C) : ");
            String saisie = sc.nextLine().toUpperCase(); //le fait que la demande soit en maj ou min ne fait pas buguer le programme
            if (saisie.equals("A")) {
                return 'A';
            } else if (saisie.equals("B")) {
                return 'B';
            } else if (saisie.equals("C")) {
                return 'C';
            } else {
                System.out.println("Categorie inexistante, recommencez.");
            }
        }
    }

    public void deposer() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nom du client : ");
        String nom = sc.nextLine();

        System.out.print("Telephone du client : ");
        String tel = sc.nextLine();

        Client client = rechercher(nom, tel);
        if (client == null) {
            System.out.print("Nouveau client ajoute, email ? (ne rien mettre si vous ne voulez pas) : ");
            String email = sc.nextLine();
            if (email.length() == 0) {
                client = ajouter(nom, tel);
            } else {
                client = ajouter(nom, tel, email);
            }
        }
        boolean ajouterVetement = true;

        while (ajouterVetement) {
            int typePresta = lireEntier(sc, "Type de prestation (1: Express, 2: Standard, 3: Intensive) : ", 1, 3);
            char cat = lireCategorie(sc);
            double prix = 0.0; //valeur de default
            if (typePresta == 1) {
                System.out.print("Repassage souhaite (true/false) : ");
                boolean repassage = sc.nextBoolean();
                prix = ajouter(client, cat, repassage);
            } else if (typePresta == 2) {
                prix = ajouter(client, cat);
            } else if (typePresta == 3) {
                System.out.print("Type de tache (1: sueur, 2: vin, 3: graisse, 4: encre) : ");
                int typeTache = sc.nextInt();
                prix = ajouter(client, cat, typeTache);
            }
            System.out.println("Prix de la prestation : " + prix + " euros");
            System.out.print("Ajouter un autre vetement ? (o/n) : ");
            String reponse = sc.nextLine();
            if (reponse.equals("o") == false) { //si la reponse n'est pas egale à "o", la boucle while s'arrete
                ajouterVetement = false;
            }
        }
    }

    public void retirer() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nom du client : ");
        String nom = sc.nextLine();
        System.out.print("Telephone du client : ");
        String tel = sc.nextLine();
        Client client = rechercher(nom, tel);
        if (client == null) {
            System.out.println("Client introuvable.");
            return;
        }
        Depot[] vetementDuClient = new Depot[nbreDepots]; //on rassemble les depots en attente de retrait pour ce client
        int nbreVetement = 0;
        for (int i = 0; i < nbreDepots; i++) {
            Depot d = tabDepots[i];
            if (d.client.EstcequecestMoi(nom, tel) && d.dateR == null) {
                vetementDuClient[nbreVetement] = d;
                nbreVetement++;
            }
        }
        if (nbreVetement == 0) {
            System.out.println("Aucun vetement en attente de retrait pour ce client.");
            return;
        }
        System.out.println("Vetements en attente de retrait :"); 
        for (int i = 0; i < nbreVetement; i++) { //affiche les vetements du client et ses caracteristiques
            System.out.println((i + 1) + ") " + vetementDuClient[i].toString());
        }
        
        int choix = lireEntier(sc, "Numero du vetement a retirer : ", 1, nbreVetement);
        Depot vetementChoisi = vetementDuClient[choix - 1];
        vetementChoisi.retirer(); // la methode retirer de la classe depot
        DepotsRetires++;
        System.out.println("Retrait enregistre.");
    }

    public void lister(LocalDate dateD) {
        boolean trouve = false;
        for (int i = 0; i < nbreDepots; i++) {
            if (tabDepots[i].JourDepot(dateD)) {
                System.out.println(tabDepots[i]);
                trouve = true;
            }
        }
        if (!trouve) {
            System.out.println("Aucun depot effectue le " + dateD + ".");
        }
    }

    public void lister(String nom, String tel, LocalDate dateDeb, LocalDate dateFin) {
        Client c = rechercher(nom, tel);
        if (c == null) {
            System.out.println("Client introuvable.");
            return;
        }

        boolean trouve = false;
        for (int i = 0; i < nbreDepots; i++) {
            if (tabDepots[i].estLeClient(c) && tabDepots[i].DansDepotEntre(dateDeb, dateFin)) {
                System.out.println(tabDepots[i]);
                trouve = true;
            }
        }
        if (!trouve) {
            System.out.println("Aucun depot pour ce client entre le " + dateDeb + " et le " + dateFin + ".");
        }
    }

    public void versFichierClients() throws IOException {
        FileWriter fw = new FileWriter(FICH_CLIENTS);
        for (int i = 0; i < nbreClients; i++) {
            String chaine = tabClients[i].versFichier();
            fw.write(chaine + System.lineSeparator());
        }
        fw.close();
    }

    public void depuisFichierClients() throws IOException {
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

    public void versFicherDepots() throws IOException {
        FileWriter fw = new FileWriter(FICH_DEPOTS);
        for (int i = 0; i < nbreDepots; i++) {
            String chaine = tabDepots[i].versFichier();
            fw.write(chaine + System.lineSeparator());
        }
        fw.close();
    }

    public void depuisFichierDepots() throws IOException {
        FileReader fr = new FileReader(FICH_DEPOTS);
        BufferedReader br = new BufferedReader(fr);
        String ligne = br.readLine();
        nbreDepots = 0;
        while (ligne != null) {
            //ligne 1
            String[] infos1 = ligne.split(" : ");
            int num = Integer.parseInt(infos1[0]); //pour convertir un string en int
            LocalDateTime DateD = LocalDateTime.parse(infos1[1]); //pour convertir un string en date
            LocalDateTime DateR = null;
            if (infos1.length == 3) {
                DateR = LocalDateTime.parse(infos1[2]);
            }
            // ligne 2
            String[] infos2 = br.readLine().split(" : ");
            Client c = rechercher(infos2[0], infos2[1]);
            // ligne 3
            String[] infos3 = br.readLine().split(" : ");
            char categorie = infos3[0].charAt(0); //charAt transforme un char en string, le 0 correspond au 1er charactere
            double prix = Double.parseDouble(infos3[infos3.length - 1]);
            Prestation prest;
            if (infos3.length == 2) {
                prest = new PrestationStandard(categorie);
            } else if (infos3[1].equals("true") || infos3[1].equals("false")) {
                prest = new PrestationExpress(categorie, Boolean.parseBoolean(infos3[1])); //pour convertir un string en boolean
            } else {
                prest = new PrestationIntensive(categorie, Integer.parseInt(infos3[1]));//pour convertir un string en int
            }

            Depot de = new Depot(num, c, prest, prix, DateD);
            de.DateRfichier(DateR);
            tabDepots[nbreDepots] = de;
            nbreDepots++;
            ligne = br.readLine();
        }
        fr.close();
    }

}
