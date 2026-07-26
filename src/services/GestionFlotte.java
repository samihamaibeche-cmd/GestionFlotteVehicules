package services;

import model.Vehicule;
import java.util.ArrayList;

public class GestionFlotte {

    private ArrayList<Vehicule> vehicules;
    private double revenuTotal;

    public GestionFlotte() {
        vehicules = new ArrayList<>();
        revenuTotal = 0;
    }

    // Ajouter un véhicule
    public void ajouterVehicule(Vehicule vehicule) {
        vehicules.add(vehicule);
    }

    // Afficher tous les véhicules
    public void afficherVehicules() {

        if (vehicules.isEmpty()) {
            System.out.println("Aucun véhicule enregistré.");
            return;
        }

        for (Vehicule v : vehicules) {
            System.out.println(v);
        }
    }

    // Rechercher un véhicule par son ID
    public Vehicule rechercherVehicule(String id) {

        id = id.trim();

        for (Vehicule v : vehicules) {

            if (v.getId().trim().equalsIgnoreCase(id)) {
                return v;
            }
        }

        return null;
    }

    // Louer un véhicule
    public void louerVehicule(String id) {

        Vehicule vehicule = rechercherVehicule(id);

        if (vehicule == null) {
            System.out.println("Véhicule introuvable.");
            return;
        }

        if (!vehicule.estDisponible()) {
            System.out.println("Le véhicule est déjà loué.");
            return;
        }

        vehicule.louer();
        vehicule.incrementerLocations();
        vehicule.ajouterKilometrage(150);

        revenuTotal += vehicule.calculerTarifLocation();

        System.out.println("Location effectuée avec succès.");
    }

    // Retourner un véhicule
    public void retournerVehicule(String id) {

        Vehicule vehicule = rechercherVehicule(id);

        if (vehicule == null) {
            System.out.println("Véhicule introuvable.");
            return;
        }

        vehicule.retourner();

        System.out.println("Retour effectué avec succès.");
    }

    // Nombre total de véhicules
    public int nombreVehicules() {
        return vehicules.size();
    }

    // Nombre de véhicules disponibles
    public int nombreDisponibles() {

        int compteur = 0;

        for (Vehicule v : vehicules) {

            if (v.estDisponible()) {
                compteur++;
            }
        }

        return compteur;
    }

    // Nombre de véhicules loués
    public int nombreLoues() {
        return vehicules.size() - nombreDisponibles();
    }

    // Revenu total
    public double getRevenuTotal() {
        return revenuTotal;
    }

    // Kilométrage moyen
    public double kilometrageMoyen() {

        if (vehicules.isEmpty()) {
            return 0;
        }

        int somme = 0;

        for (Vehicule v : vehicules) {
            somme += v.getKilometrage();
        }

        return (double) somme / vehicules.size();
    }

    // Afficher les statistiques
    public void afficherStatistiques() {

        System.out.println("\n========== STATISTIQUES ==========");
        System.out.println("Nombre total : " + nombreVehicules());
        System.out.println("Disponibles : " + nombreDisponibles());
        System.out.println("Loués : " + nombreLoues());
        System.out.println("Revenu total : " + getRevenuTotal() + " $");
        System.out.println("Kilométrage moyen : " + kilometrageMoyen() + " km");

        System.out.println("\nVéhicules nécessitant un entretien :");

        boolean entretien = false;

        for (Vehicule v : vehicules) {

            if (v.isEntretienNecessaire()) {
                System.out.println(v.getId() + " - " + v.getMarque() + " " + v.getModele());
                entretien = true;
            }
        }

        if (!entretien) {
            System.out.println("Aucun véhicule.");
        }
    }
}