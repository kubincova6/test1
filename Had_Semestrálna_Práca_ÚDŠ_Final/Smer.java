
/**
 * Enumeration class Smer - write a description of the enum class here
 * 
 * @author (your name here)
 * @version (version number or date here)
 */
public enum Smer {
    HORE(0, -1),
    DOLE(0, 1),
    VPRAVO(1, 0),
    VLAVO(-1, 0);
    
private final int vektorX;
private final int vektorY;

    Smer(int vektorX, int vektorY){
    this.vektorX = vektorX;
    this.vektorY = vektorY;
    }

    public int getVektorX(){
    return this.vektorX;
    }

    public int getVektorY(){
    return this.vektorY;
    }
}