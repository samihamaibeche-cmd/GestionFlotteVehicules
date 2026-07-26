package model;

public class Location {

    private Client client;
    private Vehicule vehicule;
    private int nombreJours;

    public Location(Client client, Vehicule vehicule, int nombreJours) {
        this.client = client;
        this.vehicule = vehicule;
        this.nombreJours = nombreJours;
    }

    public double calculerMontant() {
        return vehicule.calculerTarifLocation() * nombreJours;
    }

    @Override
    public String toString() {
        return client.getNom() + " loue " +
                vehicule.getMarque() + " " +
                vehicule.getModele() +
                " pendant " + nombreJours +
                " jours. Montant : " +
                calculerMontant() + " $";
    }
}