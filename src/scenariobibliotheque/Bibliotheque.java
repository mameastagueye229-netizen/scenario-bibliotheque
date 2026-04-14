/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package scenariobibliotheque;

/**
 *
 * @author DELL
 */
  import java.util.ArrayList;

public class Bibliotheque {
  

    ArrayList<Livre> listeDeLivres = new ArrayList<>();

    public void ajouterLivre(Livre nouveauLivre) {
        listeDeLivres.add(nouveauLivre);
    }

    public void afficherTout() {
      
        for (Livre i : listeDeLivres) {
           i.afficherLivre();
        }
    }
}
