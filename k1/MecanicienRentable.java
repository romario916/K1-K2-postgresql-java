package k1;

public class MecanicienRentable {
    private String mecanicien;
    private double coutReparationRapporte;
    public MecanicienRentable(String mecanicien, double coutReparationRapporte) {
        this.mecanicien = mecanicien;
        this.coutReparationRapporte = coutReparationRapporte;
    }
    public String getMecanicien() {
        return mecanicien;
    }
    public void setMecanicien(String mecanicien) {
        this.mecanicien = mecanicien;
    }
    public double getCoutReparationRapporte() {
        return coutReparationRapporte;
    }
    public void setCoutReparationRapporte(double coutReparationRapporte) {
        this.coutReparationRapporte = coutReparationRapporte;
    }
}
