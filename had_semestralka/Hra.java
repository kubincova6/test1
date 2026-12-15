import fri.shapesge.Manazer;

public class Hra {
    private static final int VELKOST_KROKU = 30;
    private static final int SIRKA = 300;
    private static final int VYSKA = 300;
    
    private final Manazer manazer;
    private final HadSegment had;
    private final Jedlo jedlo;
    private Smer smer;
    private Smer poslednySmer;
    private boolean koniec;
    private boolean bezi;
    public Hra() {
        this.had = new HadSegment(new Poloha(5 * VELKOST_KROKU, 5 * VELKOST_KROKU));
        this.jedlo = new Jedlo(new Poloha(0,0));
        this.smer = Smer.VPRAVO;
        this.poslednySmer = Smer.VPRAVO;
        this.koniec = false;
        this.bezi = false;
        this.premiestniJedlo();
        this.manazer = new Manazer();
        this.manazer.spravujObjekt(this);
    }
    
    public void posunHore(){
        if (this.poslednySmer != Smer.DOLE){
            this.smer = Smer.HORE;
            this.bezi = true;
        }
    }
    
    public void posunDole(){
        if(this.poslednySmer != Smer.HORE){
            this.smer = Smer.DOLE;
            this.bezi = true;
        }
    }
    
    public void posunVlavo(){
        if(this.poslednySmer != Smer.VPRAVO){
            this.smer = smer.VLAVO;
            this.bezi = true;
        }
    }
    
    public void posunVpravo(){
        if(this.poslednySmer != Smer.VLAVO){
            this.smer = Smer.VPRAVO;
            this.bezi = true;
        }
    }
    
    public void tik(){
        if(this.koniec || !this.bezi) {
            return;
        }
        
        Poloha nova = this.getNovaPoloha(this.smer);
        if(nova.getX() < 0 || nova.getY() < 0
                || nova.getX() + VELKOST_KROKU > SIRKA || nova.getY() + VELKOST_KROKU > VYSKA) {
            this.koniec = true;
            return;
        }
        this.poslednySmer = this.smer;

        Poloha staryChvost = this.had.getPoslednaPoloha();
        this.had.pohniNaNovuPoziciu(nova);

        if (this.had.narazilDoSeba()) {
            this.koniec = true;
        } else if (nova.getX() == this.jedlo.getPoloha().getX()
                && nova.getY() == this.jedlo.getPoloha().getY()) {
            this.had.pridajSegment(new HadSegment(staryChvost));
            this.premiestniJedlo();
        }
    }

    private Poloha getNovaPoloha(Smer smer) {
        return this.had.getPoloha().getNext(smer, VELKOST_KROKU);
    }

    private void premiestniJedlo() {
        Poloha p;
        do {
            int x = (int)(Math.random() * (SIRKA / VELKOST_KROKU)) * VELKOST_KROKU;
            int y = (int)(Math.random() * (VYSKA / VELKOST_KROKU)) * VELKOST_KROKU;
            p = new Poloha(x, y);
        } while (this.had.obsahujePolohu(p));
        this.jedlo.setPoloha(p);
    }
}
    
    
