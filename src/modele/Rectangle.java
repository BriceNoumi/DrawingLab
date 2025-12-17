package modele;

import java.awt.*;

public class Rectangle extends Forme{
    public Rectangle(Point origine, int largeur, int longueur) {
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
        graphics.drawRect(getX(),getY(), getLargeur(),getLongueur());
    }
}
