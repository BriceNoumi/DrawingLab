package modele;

import java.awt.*;

public class Ellipse extends Forme{
    public Ellipse(Point origine, int largeur, int longueur) {
        super(origine, largeur, longueur);
    }

    public boolean isPlein() {
        return plein;
    }

    public void setPlein(boolean plein) {
        this.plein = plein;
    }

    private boolean plein;


    @Override
    public void dessiner(Graphics graphics) {
        graphics.drawOval(getX(),getY(),getLargeur(),getLongueur());
    }
}
