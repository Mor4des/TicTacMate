import javax.swing.*;
import java.awt.*;
import java.lang.reflect.Field;
import java.util.ArrayList;

public class GamePanel extends JPanel {
    GameFrame frame;
    int unitsize,schwarzfigurenanzahl = 6,weissfigurenanzahl = 6;
    ArrayList<Figur> Figuren = new ArrayList<>();
    Figur selected = null;
    boolean weissamzug = true,punktebekommen = false;

    int gewinner,punkte_spieler1 = 0,punkte_spieler2 = 0;

    Figur[] Feld = new Figur[9];
    int[] FarbenFeld = new int[9];

    Image Turm_weiss = new ImageIcon(getClass().getResource("Assets/Turm_weiss.png")).getImage();
    Image Turm_schwarz = new ImageIcon(getClass().getResource("Assets/Turm_schwarz.png")).getImage();
    Image Laeufer_weiss = new ImageIcon(getClass().getResource("Assets/Laeufer_weiss.png")).getImage();
    Image Laeufer_schwarz = new ImageIcon(getClass().getResource("Assets/Laeufer_schwarz.png")).getImage();
    Image Pferd_weiss = new ImageIcon(getClass().getResource("Assets/Pferd_weiss.png")).getImage();
    Image Pferd_schwarz = new ImageIcon(getClass().getResource("Assets/Pferd_schwarz.png")).getImage();

    Turm turm1,turm2,turm3,turm4;
    Laeufer laeufer1,laeufer2,laeufer3,laeufer4;
    Pferd pferd1,pferd2,pferd3,pferd4;

    GamePanel(GameFrame frame,int punkte_spieler1, int punkte_spieler2){
        this.frame = frame;
        this.punkte_spieler1 = punkte_spieler1;
        this.punkte_spieler2 = punkte_spieler2;
        this.unitsize = frame.unitsize;
        this.setSize(frame.getSize());
        this.setFocusable(true);
        this.revalidate();
        repaint();
        Figurenhinzufuegen();

        this.setVisible(true);

    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponents(g);
        drawbackground(g);
        drawFiguren(g);
    }

    public void drawbackground(Graphics g){
        Graphics2D g2D = (Graphics2D) g;
        g2D.setColor(new Color(225,241,255));
        g2D.fillRect(0,0,frame.screenwidth,frame.screenheight);
        int tileSize = frame.unitsize;
        for (int y = 1*tileSize; y < 4*tileSize; y += tileSize) {
            for (int x = 2*tileSize; x < 5*tileSize; x += tileSize) {
                if ((x / tileSize + y / tileSize) % 2 == 0) {
                    g2D.setColor(Color.white);
                } else {
                    g2D.setColor(new Color(0, 0, 215));
                }
                g2D.fillRect(x, y, tileSize, tileSize);
                g2D.setColor(Color.black);
                g2D.drawRect(x,y,tileSize,tileSize);
            }
        }
        g2D.setColor(Color.black);
        g2D.drawRect(2*tileSize,tileSize,3*tileSize,3*tileSize);
        g2D.setFont(new Font("Monospaced",Font.BOLD,50));
        if(gewinner == 0) {
            if (weissamzug) {
                g2D.drawString("Weiss ist am Zug", (int) (1.95 * unitsize), unitsize / 2);
            } else {
                g2D.drawString("Schwarz ist am Zug", (int) (1.8 * unitsize), unitsize / 2);
            }
        }
        g2D.setColor(new Color(255,75,97));
        if(selected != null)
            g2D.fillRect(selected.posX,selected.posY,unitsize,unitsize);
        g2D.setColor(Color.black);
        g2D.setFont(new Font("Monospaced",Font.BOLD,40));
        g2D.drawString(punkte_spieler1 + ":" + punkte_spieler2,(int) (3.3 * unitsize), (int) (unitsize*0.88));
    }

    public void drawFiguren(Graphics g){
        Graphics2D g2D = (Graphics2D) g;
        for(Figur t:Figuren){
            if(t.white == true){
                //weiss
                if(t.getClass().equals(Turm.class)){
                    g2D.drawImage(Turm_weiss,t.posX+10,t.posY+10,unitsize-20,unitsize-20,this);
                }else if(t.getClass().equals(Pferd.class)){
                    g2D.drawImage(Pferd_weiss,t.posX+10,t.posY+10,unitsize-20,unitsize-20,this);
                }else if(t.getClass().equals(Laeufer.class)){
                    g2D.drawImage(Laeufer_weiss,t.posX+10,t.posY+10,unitsize-20,unitsize-20,this);
                }

            }else{
                //schwarz
                if(t.getClass().equals(Turm.class)){
                    g2D.drawImage(Turm_schwarz,t.posX+10,t.posY+10,unitsize-20,unitsize-20,this);
                }else if(t.getClass().equals(Pferd.class)){
                    g2D.drawImage(Pferd_schwarz,t.posX+10,t.posY+10,unitsize-20,unitsize-20,this);
                }else if(t.getClass().equals(Laeufer.class)){
                    g2D.drawImage(Laeufer_schwarz,t.posX+10,t.posY+10,unitsize-20,unitsize-20,this);
                }
            }
        }
        winnercheck();
        if (gewinner != 0){
            g2D.setColor(Color.red);
            if (gewinner == 1) {
                g2D.drawString("Weiss hat gewonnen", (int) (1.95 * unitsize), unitsize / 2);
                frame.disablebuttons();
                drawbutton(g);
            } else {
                g2D.drawString("Schwarz hat gewonnen", (int) (1.8 * unitsize), unitsize / 2);
                frame.disablebuttons();
                drawbutton(g);
            }
            if(!frame.neuesspiel.isEnabled()) {
                frame.neuesspiel.setEnabled(true);
                frame.setFocusable(true);
                frame.revalidate();
            }
            if(!punktebekommen){
                if (gewinner == 1) {
                    punkte_spieler1++;
                }else{
                    punkte_spieler2++;
                }
                punktebekommen = true;
            }
            repaint();
        }

    }

    public void Figurenhinzufuegen(){
        turm1 = new Turm(0,unitsize,true,this);
        turm2 = new Turm(unitsize,unitsize,true,this);
        turm3 = new Turm(5*unitsize,unitsize,false,this);
        turm4 = new Turm(6*unitsize,unitsize,false,this);
        laeufer1 = new Laeufer(0,2*unitsize,true,this);
        laeufer2 = new Laeufer(unitsize,2*unitsize,true,this);
        laeufer3 = new Laeufer(5*unitsize,2*unitsize,false,this);
        laeufer4 = new Laeufer(6*unitsize,2*unitsize,false,this);
        pferd1 = new Pferd(0,3*unitsize,true,this);
        pferd2 = new Pferd(unitsize,3*unitsize,true,this);
        pferd3 = new Pferd(5*unitsize,3*unitsize,false,this);
        pferd4 = new Pferd(6*unitsize,3*unitsize,false,this);

        Figuren.add(turm1);
        Figuren.add(turm2);
        Figuren.add(turm3);
        Figuren.add(turm4);
        Figuren.add(laeufer1);
        Figuren.add(laeufer2);
        Figuren.add(laeufer3);
        Figuren.add(laeufer4);
        Figuren.add(pferd1);
        Figuren.add(pferd2);
        Figuren.add(pferd3);
        Figuren.add(pferd4);
    }

    public void setzen(int feldnummer){
        if(selected == null)
            return;
        if(legalmove(feldnummer,true)) {
            for(int i = 0;i<9;i++){
                if(Feld[i] != null) {
                    if (Feld[i].equals(selected))
                        Feld[i] = null;
                }
            }
            Feld[feldnummer] = selected;
            Figuren.remove(selected);
            Figuren.add(selected);
            selected = null;
            if (weissamzug) {
                weissamzug = false;
            } else {
                weissamzug = true;
            }
        }
        repaint();
    }
    public void schlagen(int wirdgeschlagen){
        if(((selected.white && !Feld[wirdgeschlagen].white) || (!selected.white && Feld[wirdgeschlagen].white)) && legalmove(wirdgeschlagen,false)) {
            Figur geschlagen = Feld[wirdgeschlagen];
            if(geschlagen.white) {
                weissfigurenanzahl--;
            }else{
                schwarzfigurenanzahl--;
            }
            setzen(wirdgeschlagen);
            Figuren.remove(geschlagen);
        }

    }

    public boolean legalmove(int feldnummer,boolean bewegen){
        boolean legalmove = false;
        switch(feldnummer){
            case 0:
                legalmove = selected.move(2*unitsize,unitsize,bewegen,0);
                break;
            case 1:
                legalmove = selected.move(3*unitsize,unitsize,bewegen,1);
                break;
            case 2:
                legalmove = selected.move(4*unitsize,unitsize,bewegen,2);
                break;
            case 3:
                legalmove = selected.move(2*unitsize,2*unitsize,bewegen,3);
                break;
            case 4:
                legalmove = selected.move(3*unitsize,2*unitsize,bewegen,4);
                break;
            case 5:
                legalmove = selected.move(4*unitsize,2*unitsize,bewegen,5);
                break;
            case 6:
                legalmove = selected.move(2*unitsize,3*unitsize,bewegen,6);
                break;
            case 7:
                legalmove = selected.move(3*unitsize,3*unitsize,bewegen,7);
                break;
            case 8:
                legalmove = selected.move(4*unitsize,3*unitsize,bewegen,8);
                break;
        }
        return legalmove;
    }

    public boolean collision(Figur ausgewaehlt,int nextpos,boolean xrichtung){
        if(xrichtung){
            if(ausgewaehlt.posY == 150) {
                return Feld[1] != null;
            }else if(ausgewaehlt.posY == 300)
                return Feld[4] != null;
            return Feld[7] != null;

        }
        if(ausgewaehlt.posX == 300) {
            return Feld[3] != null;
        }else if(ausgewaehlt.posX == 450)
            return Feld[4] != null;
        return Feld[5] != null;
    }

    public void winnercheck() {
        for (int i = 0; i < FarbenFeld.length; i++) {
            if (Feld[i] != null) {
                if (Feld[i].white) {
                    FarbenFeld[i] = 1;
                } else {
                    FarbenFeld[i] = 2;
                }
            } else {
                FarbenFeld[i] = 0;
            }
        }
        if ((FarbenFeld[0] == 1 && FarbenFeld[1] == 1 && FarbenFeld[2] == 1) || (FarbenFeld[3] == 1 && FarbenFeld[4] == 1 && FarbenFeld[5] == 1) || (FarbenFeld[6] == 1 && FarbenFeld[7] == 1 && FarbenFeld[8] == 1))
            gewinner = 1;
        if ((FarbenFeld[0] == 1 && FarbenFeld[3] == 1 && FarbenFeld[6] == 1) || (FarbenFeld[1] == 1 && FarbenFeld[4] == 1 && FarbenFeld[7] == 1) || (FarbenFeld[2] == 1 && FarbenFeld[5] == 1 && FarbenFeld[8] == 1))
            gewinner = 1;
        if ((FarbenFeld[0] == 1 && FarbenFeld[4] == 1 && FarbenFeld[8] == 1) || (FarbenFeld[2] == 1 && FarbenFeld[4] == 1 && FarbenFeld[6] == 1))
            gewinner = 1;
        if ((FarbenFeld[0] == 2 && FarbenFeld[1] == 2 && FarbenFeld[2] == 2) || (FarbenFeld[3] == 2 && FarbenFeld[4] == 2 && FarbenFeld[5] == 2) || (FarbenFeld[6] == 2 && FarbenFeld[7] == 2 && FarbenFeld[8] == 2))
            gewinner = 2;
        if ((FarbenFeld[0] == 2 && FarbenFeld[3] == 2 && FarbenFeld[6] == 2) || (FarbenFeld[1] == 2 && FarbenFeld[4] == 2 && FarbenFeld[7] == 2) || (FarbenFeld[2] == 2 && FarbenFeld[5] == 2 && FarbenFeld[8] == 2))
            gewinner = 2;
        if ((FarbenFeld[0] == 2 && FarbenFeld[4] == 2 && FarbenFeld[8] == 2) || (FarbenFeld[2] == 2 && FarbenFeld[4] == 2 && FarbenFeld[6] == 2))
            gewinner = 2;
        if(weissfigurenanzahl<3)
            gewinner = 2;
        if(schwarzfigurenanzahl<2)
            gewinner = 1;

    }

    public void drawbutton(Graphics g){
        Graphics2D g2D = (Graphics2D) g;
        g2D.setColor(Color.black);
        g2D.setFont(new Font("Monospaced",Font.BOLD,30));
        g2D.drawRoundRect((int) (2.75*unitsize),(int) (4.25*unitsize),(int) (1.5*unitsize),unitsize/2,30,30);
        g2D.drawString("Neues Spiel",(int) (2.85*unitsize),(int) (4.55*unitsize));
    }
}

