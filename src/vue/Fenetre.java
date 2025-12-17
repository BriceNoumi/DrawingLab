package vue;

import javax.swing.*;
import java.awt.*;

public class Fenetre extends JFrame {
    private PanneauDessin panneauDessin;

    public PanneauButtons getPanneauButtons() {
        return panneauButtons;
    }

    public PanneauDessin getPanneauDessin() {
        return panneauDessin;
    }

    private PanneauButtons panneauButtons;

    public Fenetre(String nom , Dimension dimension){
        super(nom);
        this.panneauDessin = new PanneauDessin(this, dimension,Color.WHITE);
        this.panneauButtons = new PanneauButtons(this);
        add(panneauButtons, BorderLayout.EAST);
        add(panneauDessin, BorderLayout.CENTER);
        setSize(dimension);
        setVisible(true);
    }
}
