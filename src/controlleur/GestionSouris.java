package controlleur;

import modele.*;
import modele.Rectangle;
import vue.PanneauDessin;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class GestionSouris implements MouseListener, MouseMotionListener {
    private int x1 ;
    private int x2 ;
    private int y1 ;
    private int y2;
    private PanneauDessin  panneauDessin;

    public GestionSouris(PanneauDessin panneauDessin){
        this.panneauDessin = panneauDessin;
        this.x1 = 0;
        this.x2 = 0;
        this.y1 = 0;
        this.y2 = 0;

    }

    public PanneauDessin getPanneauDessin() {
        return panneauDessin;
    }

    public void dessinerElastique(int x1, int x2, int y1 , int y2){
        int xSup, ySup, xInf , yInf;
        if(x1 > x2){
            xSup = x1 ; xInf = x2;
        }else{
            xSup = x2; xInf = x1;
        }
        if ( y1 > y2){
            ySup = y1 ; yInf = y2;
        }else {
            ySup = y2; yInf = y1;
        }

        Graphics graphics = this.panneauDessin.getGraphics();
        graphics.setXORMode(this.panneauDessin.getBackground());
        graphics.drawRect(xInf,yInf,xSup-xInf, ySup-yInf);
    }

    @Override
    public void mouseDragged(MouseEvent e) {

    }

    @Override
    public void mouseMoved(MouseEvent e) {

    }

    @Override
    public void mouseClicked(MouseEvent e) {
        System.out.println("Inside");
    }

    @Override
    public void mousePressed(MouseEvent e) {
        this.x1 = e.getX();
        this.y1 = e.getY();
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        this.y2 =e.getY();
        this.x2 = e.getX();
        dessinerElastique(x1,x2,y1,y2);
        String boutonSelectionne = this.panneauDessin.getMaFenetre().getPanneauButtons().getMonControleur().choix();

        System.out.println(boutonSelectionne);
        Forme nouvelleForme = null;
        if (boutonSelectionne.equals("Rectangle")) {
              nouvelleForme = new Rectangle(new Point(x1, y1), x2, y2);

        }else if (boutonSelectionne.equals("Carré")){
            nouvelleForme = new Carré(new Point(x1, y1), x2, y2);
        }else if (boutonSelectionne.equals("Ellipse")){
            nouvelleForme = new Ellipse(new Point(x1, y1), x2, y2);
        } else if (boutonSelectionne.equals("Circle")) {
            nouvelleForme = new Circle(new Point(x1, y1), x2, y2);
        } else if (boutonSelectionne.equals("Ligne")) {
            nouvelleForme = new Ligne(new Point(x1, y1), x2, y2);
        }


        this.panneauDessin.ajouterForme(nouvelleForme);

        this.panneauDessin.repaint();


    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}
