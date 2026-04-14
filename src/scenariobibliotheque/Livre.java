/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package scenariobibliotheque;

/**
 *
 * @author DELL
 */
public class Livre {
  

    String titre;
    int nbPages;
    Auteur auteur; 

  
    public Livre(String titre, int nbPages, Auteur auteur) {
        this.titre = titre;
        this.nbPages = nbPages;
        this.auteur = auteur;
    }

   
    public void afficherLivre() {
        System.out.println("Livre : " + titre + " [" + nbPages + " pages]");
      
        this.auteur.afficherAuteur();
        System.out.println();
    }
    
}

