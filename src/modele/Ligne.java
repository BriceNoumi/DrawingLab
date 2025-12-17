package modele;

import java.awt.*;

public class Ligne extends Forme{
    public Ligne(Point origine, int largeur, int longueur) {
        super(origine, largeur, longueur);
    }

    @Override
    public void dessiner(Graphics graphics) {
        graphics.drawLine(getX(), getY(), getLargeur(), getLongueur());
    }
}
