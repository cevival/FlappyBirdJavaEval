package flappy.models;

import java.awt.*;

public class TexteFlottant {

    private int x;
    private  int y;
    private int duree;
    private final String texte;

    public TexteFlottant(int x, int y, String texte){

        this.x = x;
        this.y = y;
        this.texte = texte;
        this.duree = 180;
    }

    public void update(){
        y -= 1;
        duree--;
    }

    public void dessiner(Graphics2D dessin){
        float alpha = (float) duree / 180f;
        dessin.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));
        dessin.setColor(Color.YELLOW);
        dessin.setFont(new Font("Arial", Font.BOLD, 22));
        dessin.drawString(texte, x, y);
        dessin.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
    }

    public boolean estTermine(){
        return duree <= 0;
    }
}
