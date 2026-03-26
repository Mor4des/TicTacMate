public abstract class Figur {
    int posX;
    int posY;
    boolean white,gesetzt = false;
    GamePanel panel;
    public Figur(int posX, int posY,boolean white,GamePanel panel) {
        this.posX = posX;
        this.posY = posY;
        this.white = white;
        this.panel = panel;
    }

    abstract boolean move(int posX, int posY,boolean bewegen,int Feldnummer);
}