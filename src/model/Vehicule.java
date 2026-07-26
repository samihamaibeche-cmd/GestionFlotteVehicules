package model;

import interfaces.Entretenable;
import interfaces.Louable;

public abstract class Vehicule implements Louable, Entretenable {

    private String id;
    private String marque;
    private String modele;
    private int annee;
    private double prixLocation;
    private boolean disponible;

    // Nouveaux attributs
    private int kilometrage;
    private int nombreLocations;
    private boolean entretienNecessaire;

    public Vehicule(String id, String marque, String modele, int annee,
                    double prixLocation, boolean disponible) {

        this.id = id;
        this.marque = marque;
        this.modele = modele;
        this.annee = annee;
        this.prixLocation = prixLocation;
        this.disponible = disponible;

        this.kilometrage = 0;
        this.nombreLocations = 0;
        this.entretienNecessaire = false;
    }

    // Getters

    public String getId() {
        return id;
    }

    public String getMarque() {
        return marque;
    }

    public String getModele() {
        return modele;
    }

    public int getAnnee() {
        return annee;
    }

    public double getPrixLocation() {
        return prixLocation;
    }

    public boolean estDisponible() {
        return disponible;
    }

    public int getKilometrage() {
        return kilometrage;
    }

    public int getNombreLocations() {
        return nombreLocations;
    }

    public boolean isEntretienNecessaire() {
        return entretienNecessaire;
    }

    // Setter

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    // Gestion des locations

    public void incrementerLocations() {
        nombreLocations++;
    }

    public void ajouterKilometrage(int km) {
        kilometrage += km;

        if (kilometrage >= 10000) {
            entretienNecessaire = true;
        }
    }

    // Interface Louable

    @Override
    public void louer() {
        disponible = false;
        incrementerLocations();
    }

    @Override
    public void retourner() {
        disponible = true;
    }

    // Interface Entretenable

    @Override
    public void effectuerEntretien() {
        entretienNecessaire = false;
        kilometrage = 0;
    }

    // Tarif selon le type de véhicule

    public abstract double calculerTarifLocation();

    @Override
    public String toString() {

        return id + " - " + marque + " " + modele +
                " (" + annee + ")" +
                " | Prix : " + prixLocation + "$" +
                " | Disponible : " + disponible +
                " | Km : " + kilometrage +
                " | Locations : " + nombreLocations +
                " | Entretien : " +
                (entretienNecessaire ? "Oui" : "Non");
    }
}