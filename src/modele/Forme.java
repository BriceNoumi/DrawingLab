package modele;

import java.awt.*;

public abstract class Forme implements Dessinable {
    public int getLargeur() {
        return largeur;
    }

    public void setLargeur(int largeur) {
        this.largeur = largeur;
    }

    private int largeur;

    public Point getOrigine() {
        return origine;
    }

    public void setOrigine(Point origine) {
        this.origine = origine;
    }

    private Point origine;

    public int getLongueur() {
        return longueur;
    }

    public void setLongueur(int longueur) {
        this.longueur = longueur;
    }

    private int longueur;

    public Forme(Point origine, int largeur, int longueur){
        this.largeur = largeur;
        this.longueur = longueur;
        this.origine = origine;


    };
    public  int getX(){
        return (int) getOrigine().getX();
    }

    public  int getY(){
        return (int) getOrigine().getY();
    };


}
