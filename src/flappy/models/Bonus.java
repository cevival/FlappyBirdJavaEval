package flappy.models;

import flappy.Principal;
import flappy.utils.Utils;

import java.awt.*;

public class Bonus extends Sprite {

    public Bonus() {
        largeur = 25;
        vitesse = 6;
        couleur = Color.YELLOW;
        x = Principal.LARGEUR;
        y = Utils.aleatoire(25, Principal.HAUTEUR - 25);
    }

    public void deplacement(){
    x -= vitesse;
}

public void dessiner(Graphics2D dessin){
    dessin.setColor(couleur);
    dessin.fillOval(x,y, largeur, largeur);
}

}



