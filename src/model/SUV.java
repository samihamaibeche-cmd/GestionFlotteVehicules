package model;

public class SUV extends Vehicule {

    private boolean quatreRouesMotrices;

    public SUV(String id, String marque, String modele,
               int annee, double prixLocation,
               boolean disponible, boolean quatreRouesMotrices) {

        super(id, marque, modele, annee, prixLocation, disponible);
        this.quatreRouesMotrices = quatreRouesMotrices;
    }

    public boolean isQuatreRouesMotrices() {
        return quatreRouesMotrices;
    }

    public void setQuatreRouesMotrices(boolean quatreRouesMotrices) {
        this.quatreRouesMotrices = quatreRouesMotrices;
    }

    @Override
    public double calculerTarifLocation() {
        return getPrixLocation() * 1.15;
    }

    @Override
    public String toString() {
        return super.toString() +
                " - SUV (" +
                (quatreRouesMotrices ? "4x4" : "2 roues motrices") +
                ")";
    }
}