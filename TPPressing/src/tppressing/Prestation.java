/* Earine BOURHIS LEZIER, Angelle DE PASTORS
 * Groupe D
 * L'objectif du TP est d'écrire un programme permettant de gérer les activités d'un pressing. 
 * 17/11/26
 */
package tppressing;

/**
 *
 * @author USER
 */
public abstract class Prestation {
    protected char categorie;
    
    public Prestation(char categorie){
        this.categorie = categorie;
        
    }
    public abstract String toString (); // on peut la mettre en abstract car on retrouve des methodes toString() dans chacune des filles de Prestation
    
    public int IndiceCategorie() {// elle n'est pas dans toutes les filles de prestation donc ne doit pas etre abstraite
        switch (this.categorie) { // permet d'attribuer un indice aux categories pour simplifier les methodes qui utilisent les categories
            case 'A':
                return 0;
            case 'B':
                return 1;
            case 'C':
                return 2;
            default:
                return 3;
        }
    }
    
    public double lavage(double[][] tabTarifs){// elle n'est pas dans toutes les filles de prestation donc ne doit pas etre abstraite
        return tabTarifs[0][IndiceCategorie()];
    }
    public double sechage(double[][] tabTarifs){ // elle n'est pas dans toutes les filles de prestation donc ne doit pas etre abstraite
        return tabTarifs[1][IndiceCategorie()];
    }    
    public abstract String versFichier(); // on peut la mettre en abstract car on retrouve des methodes versFichier() dans chacune des filles de Prestation
}
