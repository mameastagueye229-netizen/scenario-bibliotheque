/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package scenariobibliotheque;

/**
 *
 * @author DELL
 */
public class Scenariobibliotheque {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    
       
       
        Auteur stExupery = new Auteur("Saint-Exupery", "Antoine", 1900);
        Auteur camus = new Auteur("Camus", "Albert", 1913);

        Livre l1 = new Livre("Le Petit Prince", 96, stExupery);
        Livre l2 = new Livre("Vol de nuit", 248, stExupery);
        Livre l3 = new Livre("L'Etranger", 184, camus);

        System.out.println();
       
        Bibliotheque maBibi = new Bibliotheque();

       
        maBibi.ajouterLivre(l1);
        maBibi.ajouterLivre(l2);

  
        maBibi.afficherTout();
    }
}
       
    

   
    

