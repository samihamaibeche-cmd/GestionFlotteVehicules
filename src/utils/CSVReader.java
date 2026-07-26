package utils;

import model.*;
import services.GestionFlotte;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CSVReader {

    public static void chargerVehicules(String fichier, GestionFlotte flotte) {

        try (BufferedReader br = new BufferedReader(new FileReader(fichier))) {

            String ligne = br.readLine(); // Ignore l'entête

            while ((ligne = br.readLine()) != null) {

                String[] data = ligne.split(",");

                try {

                    String id = data[0];
                    String type = data[1];
                    String marque = data[2];
                    String modele = data[3];
                    int annee = Integer.parseInt(data[4]);
                    double prix = Double.parseDouble(data[5]);
                    boolean disponible = Boolean.parseBoolean(data[6]);

                    switch (type) {

                        case "Voiture":
                            int portes = Integer.parseInt(data[7]);
                            flotte.ajouterVehicule(
                                    new Voiture(id, marque, modele, annee, prix, disponible, portes));
                            break;

                        case "Moto":
                            int cylindree = Integer.parseInt(data[7]);
                            flotte.ajouterVehicule(
                                    new Moto(id, marque, modele, annee, prix, disponible, cylindree));
                            break;

                        case "SUV":
                            boolean quatreRoues = Boolean.parseBoolean(data[7]);
                            flotte.ajouterVehicule(
                                    new SUV(id, marque, modele, annee, prix, disponible, quatreRoues));
                            break;

                        default:
                            System.out.println("Type inconnu : " + type);
                    }

                } catch (Exception e) {
                    System.out.println("Ligne ignorée : " + ligne);
                }

            }

        } catch (IOException e) {
            System.out.println("Erreur de lecture du fichier.");
        }

    }

}