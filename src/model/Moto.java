package model;

public class Moto extends Vehicule {

    private int cylindree;

    public Moto(String id, String marque, String modele,
                int annee, double prixLocation,
                boolean disponible, int cylindree) {

        super(id, marque, modele, annee, prixLocation, disponible);
        this.cylindree = cylindree;
    }

    public int getCylindree() {
        return cylindree;
    }

    public void setCylindree(int cylindree) {
        this.cylindree = cylindree;
    }

    @Override
    public double calculerTarifLocation() {
        return getPrixLocation() * 0.9;
    }

    @Override
    public String toString() {
        return super.toString() + " - " + cylindree + " cc";
    }
}