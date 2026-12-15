import fri.shapesge.Kruh;

import fri.shapesge.Kruh;

public class Jedlo {
    private Poloha poloha;
    private final Kruh kruh;

    public Jedlo(Poloha poloha) {
        this.kruh = new Kruh();
        this.kruh.zmenFarbu("red");
        this.poloha = new Poloha(20, 60);
        this.setPoloha(poloha);
        this.kruh.zobraz();
    }

    public Poloha getPoloha() {
        return this.poloha;
    }

    public void setPoloha(Poloha poloha) {
        this.kruh.posunVodorovne(poloha.getX() - this.poloha.getX());
        this.kruh.posunZvisle(poloha.getY() - this.poloha.getY());
        this.poloha = poloha;
    }
}