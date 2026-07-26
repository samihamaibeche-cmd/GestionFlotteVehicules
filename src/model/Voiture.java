package model;

public class Voiture extends Vehicule {

    private int nombrePortes;

    public Voiture(String id, String marque, String modele,
                   int annee, double prixLocation,
                   boolean disponible, int nombrePortes) {

        super(id, marque, modele, annee, prixLocation, disponible);
        this.nombrePortes = nombrePortes;
    }

    public int getNombrePortes() {
        return nombrePortes;
    }

    public void setNombrePortes(int nombrePortes) {
        this.nombrePortes = nombrePortes;
    }

    @Override
    public double calculerTarifLocation() {
        return getPrixLocation();
    }

    @Override
    public String toString() {
        return super.toString() + " - " + nombrePortes + " portes";
    }
}