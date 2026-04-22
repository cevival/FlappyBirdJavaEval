package flappy.models;

import flappy.Principal;
import flappy.utils.Utils;

import java.awt.*;

public class Tuyau extends Sprite{

    protected int ecartement = 200;
    protected int marge = 50;
    protected int vie = 3;

    public Tuyau(){
        largeur = 100;
        vitesse = 4;
        couleur = Color.GREEN;
    }

    public void deplacement(){
        x -= vitesse;

        if(x < -largeur) {
            x = Principal.LARGEUR;
            y = Utils.aleatoire(marge + ecartement, Principal.HAUTEUR - marge);
            vie = 3;
            couleur = Color.GREEN;
        }
    }

    public void dessiner(Graphics2D dessin){
        dessin.setColor(couleur);
        dessin.fillRect(x,y, largeur, Principal.HAUTEUR);
        dessin.fillRect(x,y-ecartement-Principal.HAUTEUR, largeur, Principal.HAUTEUR);
    }

    public void recevoirDegat(){
        vie --;
        if (vie == 2) couleur = Color.ORANGE;
        else if (vie == 1) couleur = Color.RED;
        else if (vie <= 0){
            x = -largeur - 1;
        }
    }

    public int getVie(){
        return vie;
    }

    @Override
    public Zone[] getZones() {

        Zone zoneTuyauBas = new Zone(
                new Point(x, y),
                new Point(x + largeur, y),
                new Point(x, y + Principal.HAUTEUR),
                new Point(x+ largeur, y + Principal.HAUTEUR));

        Zone zoneTuyauHaut = new Zone(
                new Point(x, y - Principal.HAUTEUR),
                new Point(x + largeur, y - Principal.HAUTEUR),
                new Point(x, y - ecartement),
                new Point(x+ largeur, y - ecartement));

        return new Zone[]{zoneTuyauBas, zoneTuyauHaut};
    }
}