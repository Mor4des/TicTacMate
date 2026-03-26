import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class GameFrame extends JFrame implements ActionListener {
    public final int screenwidth = 1070;
    public final int screenheight = 800;
    public final int unitsize = 150;
    GamePanel panel;
    JButton Turm1,Turm2,Turm3,Turm4,Laeufer1,Laeufer2,Laeufer3,Laeufer4,Pferd1,Pferd2,Pferd3,Pferd4,selectedbutton,puffer,neuesspiel;
    JButton Feld1,Feld2,Feld3,Feld4,Feld5,Feld6,Feld7,Feld8,Feld9;
    ArrayList<JButton> buttonliste = new ArrayList<>();
    GameFrame(int punkte_spieler1,int punkte_spieler2){
        this.setSize(screenwidth,screenheight);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setTitle("Tic Tac Mate");
        this.setLayout(null);

        panel = new GamePanel(this,punkte_spieler1,punkte_spieler2);
        this.add(panel);
        erstellebuttons();
        this.setVisible(true);
    }

    public void Feldauswahl(int feldnunmmer){
        if (panel.selected != null) {
            if(panel.Feld[feldnunmmer] == null) {
                panel.setzen(feldnunmmer);
                selectedbutton.setEnabled(false);
            }else{
                if((panel.selected.white && !panel.Feld[feldnunmmer].white) || (!panel.selected.white && panel.Feld[feldnunmmer].white)) {
                    panel.schlagen(feldnunmmer);
                }else{
                    panel.selected = panel.Feld[feldnunmmer];
                }
            }
        } else {
            auswahlFigur(feldnunmmer);
        }
        selectedbutton = puffer;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (panel.weissamzug) {
            if (e.getSource() == Turm1) {
                panel.selected = panel.turm1;
                selectedbutton = Turm1;
            }
            if (e.getSource() == Turm2) {
                panel.selected = panel.turm2;
                selectedbutton = Turm2;
            }
            if (e.getSource() == Laeufer1) {
                panel.selected = panel.laeufer1;
                selectedbutton = Laeufer1;
            }
            if (e.getSource() == Laeufer2) {
                panel.selected = panel.laeufer2;
                selectedbutton = Laeufer2;
            }
            if (e.getSource() == Pferd1) {
                panel.selected = panel.pferd1;
                selectedbutton = Pferd1;
            }
            if (e.getSource() == Pferd2) {
                panel.selected = panel.pferd2;
                selectedbutton = Pferd2;
            }
        } else {
            if (e.getSource() == Turm3) {
                panel.selected = panel.turm3;
                selectedbutton = Turm3;
            }
            if (e.getSource() == Turm4) {
                panel.selected = panel.turm4;
                selectedbutton = Turm4;
            }
            if (e.getSource() == Laeufer3) {
                panel.selected = panel.laeufer3;
                selectedbutton = Laeufer3;
            }
            if (e.getSource() == Laeufer4) {
                panel.selected = panel.laeufer4;
                selectedbutton = Laeufer4;
            }
            if (e.getSource() == Pferd3) {
                panel.selected = panel.pferd3;
                selectedbutton = Pferd3;
            }
            if (e.getSource() == Pferd4) {
                panel.selected = panel.pferd4;
                selectedbutton = Pferd4;
            }
        }

        if (e.getSource() == Feld1) {
            Feldauswahl(0);
        }
        if (e.getSource() == Feld2) {
            Feldauswahl(1);
        }
        if (e.getSource() == Feld3) {
            Feldauswahl(2);
        }
        if (e.getSource() == Feld4) {
            Feldauswahl(3);
        }
        if (e.getSource() == Feld5) {
            Feldauswahl(4);
        }
        if (e.getSource() == Feld6) {
            Feldauswahl(5);
        }
        if (e.getSource() == Feld7) {
            Feldauswahl(6);
        }
        if (e.getSource() == Feld8) {
            Feldauswahl(7);
        }
        if (e.getSource() == Feld9) {
            Feldauswahl(8);
        }
        if(e.getSource() == neuesspiel){
            GameFrame frame = new GameFrame(panel.punkte_spieler1, panel.punkte_spieler2);
            this.dispose();
        }
        repaint();
    }
    public void auswahlFigur(int i){
        if(panel.Feld[i] != null){
            if(panel.weissamzug){
                if(panel.Feld[i].white) {
                    panel.selected = panel.Feld[i];
                    selectedbutton = puffer;
                }
            }else if(!panel.Feld[i].white) {
                panel.selected = panel.Feld[i];
                selectedbutton = puffer;
            }
        }
    }


    public void erstellebuttons(){

        Turm1 = new JButton();
        Turm2 = new JButton();
        Turm3 = new JButton();
        Turm4 = new JButton();
        Laeufer1 = new JButton();
        Laeufer2 = new JButton();
        Laeufer3 = new JButton();
        Laeufer4 = new JButton();
        Pferd1 = new JButton();
        Pferd2 = new JButton();
        Pferd3 = new JButton();
        Pferd4 = new JButton();
        Feld1 = new JButton();
        Feld2 = new JButton();
        Feld3 = new JButton();
        Feld4 = new JButton();
        Feld5 = new JButton();
        Feld6 = new JButton();
        Feld7 = new JButton();
        Feld8 = new JButton();
        Feld9 = new JButton();
        neuesspiel = new JButton();
        buttonliste.add(Turm1);
        buttonliste.add(Turm2);
        buttonliste.add(Turm3);
        buttonliste.add(Turm4);
        buttonliste.add(Laeufer1);
        buttonliste.add(Laeufer2);
        buttonliste.add(Laeufer3);
        buttonliste.add(Laeufer4);
        buttonliste.add(Pferd1);
        buttonliste.add(Pferd2);
        buttonliste.add(Pferd3);
        buttonliste.add(Pferd4);
        buttonliste.add(Feld1);
        buttonliste.add(Feld2);
        buttonliste.add(Feld3);
        buttonliste.add(Feld4);
        buttonliste.add(Feld5);
        buttonliste.add(Feld6);
        buttonliste.add(Feld7);
        buttonliste.add(Feld8);
        buttonliste.add(Feld9);

        for(JButton now:buttonliste){
            now.setOpaque(false);
            now.setContentAreaFilled(false);
            now.setBorderPainted(false);
            now.addActionListener(this);
            this.add(now);
        }
        Turm1.setBounds(panel.turm1.posX,panel.turm1.posY,unitsize,unitsize);
        Turm2.setBounds(panel.turm2.posX,panel.turm2.posY,unitsize,unitsize);
        Turm3.setBounds(panel.turm3.posX,panel.turm3.posY,unitsize,unitsize);
        Turm4.setBounds(panel.turm4.posX,panel.turm4.posY,unitsize,unitsize);
        Laeufer1.setBounds(panel.laeufer1.posX,panel.laeufer1.posY,unitsize,unitsize);
        Laeufer2.setBounds(panel.laeufer2.posX,panel.laeufer2.posY,unitsize,unitsize);
        Laeufer3.setBounds(panel.laeufer3.posX,panel.laeufer3.posY,unitsize,unitsize);
        Laeufer4.setBounds(panel.laeufer4.posX,panel.laeufer4.posY,unitsize,unitsize);
        Pferd1.setBounds(panel.pferd1.posX,panel.pferd1.posY,unitsize,unitsize);
        Pferd2.setBounds(panel.pferd2.posX,panel.pferd2.posY,unitsize,unitsize);
        Pferd3.setBounds(panel.pferd3.posX,panel.pferd3.posY,unitsize,unitsize);
        Pferd4.setBounds(panel.pferd4.posX,panel.pferd4.posY,unitsize,unitsize);
        Feld1.setBounds(2*unitsize,unitsize,unitsize,unitsize);
        Feld2.setBounds(3*unitsize,unitsize,unitsize,unitsize);
        Feld3.setBounds(4*unitsize,unitsize,unitsize,unitsize);
        Feld4.setBounds(2*unitsize,2*unitsize,unitsize,unitsize);
        Feld5.setBounds(3*unitsize,2*unitsize,unitsize,unitsize);
        Feld6.setBounds(4*unitsize,2*unitsize,unitsize,unitsize);
        Feld7.setBounds(2*unitsize,3*unitsize,unitsize,unitsize);
        Feld8.setBounds(3*unitsize,3*unitsize,unitsize,unitsize);
        Feld9.setBounds(4*unitsize,3*unitsize,unitsize,unitsize);

        neuesspiel.setBounds((int)(2.75*unitsize),(int) (4.25*unitsize),(int)(unitsize*1.5),unitsize/2);
        neuesspiel.setOpaque(false);
        neuesspiel.setContentAreaFilled(false);
        neuesspiel.setBorderPainted(false);
        neuesspiel.addActionListener(this);
        this.add(neuesspiel);

        neuesspiel.setEnabled(false);
        puffer = new JButton();
    }
    public void disablebuttons(){
        for(JButton now:buttonliste){
            now.setEnabled(false);
        }
    }
}
