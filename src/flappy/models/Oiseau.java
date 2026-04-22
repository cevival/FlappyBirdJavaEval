package flappy.models;

import flappy.Principal;
import flappy.utils.Utils;

import java.awt.*;

public class Oiseau extends Sprite{

    protected float gravite = 1.0f;
    protected int vitesseX = 0;

    public Oiseau() {
        largeur = 50;
        couleur = Color.RED;
    }

    public void deplacement(){
        this.y += gravite;
        this.gravite += 0.2;
        this.x += vitesseX;
    }

    public void dessiner(Graphics2D dessin){
        dessin.setColor(couleur);
        dessin.fillOval(x,y, largeur, largeur);

        dessin.setColor(Color.ORANGE);
        int[] px = {x + largeur, x + largeur, x + largeur + 15};
        int[] py = {y + largeur / 2 - 8, y + largeur / 2 + 8, y + largeur / 2};
        dessin.fillPolygon(px, py, 3);
    }

    public void saut(){
        this.gravite = -5;
    }

    public void allerGauche(){
        this.vitesseX = -5;
    }

    public void allerDroite(){
        this.vitesseX = 5;
    }

    public void stopHorizontal(){
        this.vitesseX = 0;
    }

    public float getGravite() {
        return gravite;
    }

    public void setGravite(float gravite) {
        this.gravite = gravite;
    }

    @Override
    public Zone[] getZones(){
        Zone corps = new Zone(
                new Point(x, y),
                new Point(x + largeur, y),
                new Point(x, y + largeur),
                new Point(x + largeur, y + largeur));

        Zone bec = new Zone(
                new Point(x + largeur, y + largeur / 2 - 5),
                new Point(x + largeur + 15, y + largeur / 2 - 5),
                new Point(x + largeur, y + largeur / 2 + 5),
                new Point(x + largeur + 15, y + largeur / 2 + 5));

        return new Zone[]{corps, bec};
    }
}