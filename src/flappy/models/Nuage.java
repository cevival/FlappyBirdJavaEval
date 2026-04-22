package flappy.models;

import flappy.Principal;

import java.awt.*;

public class Nuage extends Sprite {

    public Nuage() {
        vitesse = 2;
        couleur = Color.WHITE;
    }

    @Override
    public void dessiner(Graphics2D dessin) {
        dessin.setColor(couleur);
        dessin.fillOval(x, y , largeur , largeur / 2);
    }

    @Override
    public void deplacement() {
        x -= vitesse;

        if(x < -largeur) {
            x = Principal.LARGEUR;
        }
    }
}