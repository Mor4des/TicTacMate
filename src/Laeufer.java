public class Laeufer extends  Figur{
    public Laeufer(int posX,int posY,boolean white,GamePanel panel){
        super(posX,posY,white,panel);
    }
    @Override
    boolean move(int posX,int posY,boolean bewegen,int Feldnummer) {
        if(!gesetzt && panel.FarbenFeld[Feldnummer] != 0){
            return false;
        }
        if(!gesetzt){
            this.posX = posX;
            this.posY = posY;
            gesetzt = true;
            return true;
        }
        if(this.posX == posX  ||this.posY == posY || Math.abs(this.posX-posX) != Math.abs(this.posY-posY)  ||(Math.abs(this.posX-posX) == 300 && panel.Feld[4] != null))
            return false;
        if(bewegen) {
            this.posX = posX;
            this.posY = posY;
        }
        return true;
    }
}
