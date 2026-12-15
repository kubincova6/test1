import fri.shapesge.Kruh;

public class HadSegment {
    private Poloha poloha;
    private final Kruh kruh;
    private HadSegment nextSegment;

    public HadSegment(Poloha poloha) {
        this.kruh = new Kruh();
        // Kruh sa vytvára na pozícii (20, 60), od nej počítame posuny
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

    public void pohniNaNovuPoziciu(Poloha novaPoloha) {
        Poloha staraPoloha = this.poloha;
        this.setPoloha(novaPoloha);
        if (this.nextSegment != null) {
            this.nextSegment.pohniNaNovuPoziciu(staraPoloha);
        }
    }

    public void pridajSegment(HadSegment novySegment) {
        if (this.nextSegment == null) {
            this.nextSegment = novySegment;
        } else {
            this.nextSegment.pridajSegment(novySegment);
        }
    }

    public Poloha getPoslednaPoloha() {
        if (this.nextSegment == null) {
            return this.poloha;
        }
        return this.nextSegment.getPoslednaPoloha();
    }

    public boolean obsahujePolohu(Poloha p) {
        if (this.poloha.getX() == p.getX() && this.poloha.getY() == p.getY()) {
            return true;
        }
        return this.nextSegment != null && this.nextSegment.obsahujePolohu(p);
    }

    public boolean narazilDoSeba() {
        return this.nextSegment != null && this.nextSegment.obsahujePolohu(this.poloha);
    }
}