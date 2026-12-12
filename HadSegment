public class HadSegment
{
    private Poloha poloha;
    private final Kruh kruh;
    private HadSegment nextSegment;
    
    public HadSegment(Poloha poloha){
        this.poloha = poloha;
    }
    
    public Poloha getPoloha(){
        return this.poloha;
    }

    public void setPoloha(Poloha poloha){
        this.poloha = poloha;
    }
    
    public void pohniNaNovuPoziciu(Poloha novaPoloha){
        Poloha staraPoloha = this.poloha;
        this.setPoloha(novaPoloha);
        if (this.nextSegment != null) {
            this.nextSegment.pohniNaNovuPoziciu(staraPoloha);
        }
    }
    
    public void pridajHada(HadSegment novySegment){
        if (this.nextSegment == null) {
            this.nextSegment = novySegment;
        } else {
            this.nextSegment.pridajHada(novySegment);
        }
    }
    

}
