package K2;

public class VenteMarque {
  private String marque;
    private int nbrePiece;
    public VenteMarque(String marque, int nbrePiece) {
        this.marque = marque;
        this.nbrePiece = nbrePiece;
    }
    public String getMarque() {
        return marque;
    }
    public void setMarque(String marque) {
        this.marque = marque;
    }
    public int getNbrePiece() {
        return nbrePiece;
    }
    public void setNbrePiece(int nbrePiece) {
        this.nbrePiece = nbrePiece;
    }  
}
