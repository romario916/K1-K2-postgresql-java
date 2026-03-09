package K2;

public class VenteModele {
    private int nbreGetz;
    private int nbrePride;
    private int nbreLacetti;
    public VenteModele(int nbreGetz, int nbrePride, int nbreLacetti) {
        this.nbreGetz = nbreGetz;
        this.nbrePride = nbrePride;
        this.nbreLacetti = nbreLacetti;
    }
    public int getNbreGetz() {
        return nbreGetz;
    }
    public void setNbreGetz(int nbreGetz) {
        this.nbreGetz = nbreGetz;
    }
    public int getNbrePride() {
        return nbrePride;
    }
    public void setNbrePride(int nbrePride) {
        this.nbrePride = nbrePride;
    }
    public int getNbreLacetti() {
        return nbreLacetti;
    }
    public void setNbreLacetti(int nbreLacetti) {
        this.nbreLacetti = nbreLacetti;
    }
}
