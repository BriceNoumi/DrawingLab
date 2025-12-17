package vue;

import controlleur.GestionBoutons;

import javax.swing.*;
import java.awt.*;

public class PanneauButtons extends JPanel {
    private Fenetre maFenetre;

    private GestionBoutons monControleur;

    public Fenetre getMaFenetre() {
        return maFenetre;
    }
    public GestionBoutons getMonControleur() {
        return monControleur;
    }

    public PanneauButtons(Fenetre maFenetre){
        this.maFenetre = maFenetre;

        this.monControleur = new GestionBoutons();
        setLayout(new GridLayout(5,1));
        add(new Checkbox("Rectangle", monControleur, true));
        add(new Checkbox("Circle", monControleur, true));
        add(new Checkbox("Ligne", monControleur, true));
        add(new Checkbox("Ellipse", monControleur, true));
        add(new Checkbox("Carré", monControleur, true));



        System.out.println(this.monControleur.choix());

    }
}
