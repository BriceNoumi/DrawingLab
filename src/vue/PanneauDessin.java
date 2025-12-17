package vue;

import controlleur.GestionSouris;
import modele.Forme;
import modele.Rectangle;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class PanneauDessin extends JPanel {
    public Fenetre getMaFenetre() {
        return maFenetre;
    }

    private GestionSouris gestionSouris;


    private Fenetre maFenetre;

    public PanneauDessin(Fenetre maFenetre, Dimension dimension, Color coleurFond){

        super();
        this.dimension = dimension;
        this.maFenetre = maFenetre;
        this.coleurFond = coleurFond;

        setSize(dimension);
        setBackground(coleurFond);
        this.gestionSouris = new GestionSouris(this);
        super.addMouseListener(this.gestionSouris);
        super.addMouseMotionListener(this.gestionSouris);

    }


    public ArrayList<Forme> getListeFormes() {
        return listeFormes;
    }

    private ArrayList<Forme> listeFormes = new ArrayList<>();


    public Dimension getDimension() {
        return dimension;
    }


    private Dimension dimension;

    public void ajouterForme(Forme nouvelleForme){
        listeFormes.add(nouvelleForme);
    }

    public void viderListe(){
        listeFormes.clear();
    }

    private Color coleurFond;

    public Color getColor() {
        return coleurFond;
    }

    public void paintComponent(Graphics graphics){
        super.paintComponent(graphics);
        for(Forme f : getListeFormes()){
            f.dessiner(graphics);
        }
        graphics.dispose();
    }
}
