package k1;

public class CoutReparation {
     private String marque;
    private String nomMecanicien;
    private double coutReparation;
    public CoutReparation(String marque, String nomMecanicien, double coutReparation) {
        this.marque = marque;
        this.nomMecanicien = nomMecanicien;
        this.coutReparation = coutReparation;
    }
    public String getMarque() {
        return marque;
    }
    public String getNomMecanicien() {
        return nomMecanicien;
}
    public double getCoutReparation() {
        return coutReparation;
    }
}
