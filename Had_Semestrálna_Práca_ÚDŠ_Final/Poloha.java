

public class Poloha{
    private final int x;
    private final int y;

    public Poloha(int x, int y){
        this.x = x;
        this.y = y;
    }

    public int getX(){
        return this.x;
    }

    public int getY(){
        return this.y;
    }

    public Poloha getNext(Smer smer, int krok){
        int noveX = this.x + smer.getVektorX() * krok;
        int noveY = this.y + smer.getVektorY() * krok;
        return new Poloha(noveX, noveY);
    }
}