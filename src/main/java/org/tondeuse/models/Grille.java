package org.tondeuse.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Grille {
    @Id @GeneratedValue
    private int id;
    private int longueur;
    private int largeur;

    public Grille() {}

    public Grille(int longueur, int largeur) {
        this.longueur = longueur;
        this.largeur = largeur;
    }

//    public Grille(int id, int longueur, int largeur) {
//        this.id = id;
//        this.longueur = longueur;
//        this.largeur = largeur;
//    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getLongueur() {
        return longueur;
    }

    public void setLongueur(int longueur) {
        this.longueur = longueur;
    }

    public int getLargeur() {
        return largeur;
    }

    public void setLargeur(int largeur) {
        this.largeur = largeur;
    }
}
