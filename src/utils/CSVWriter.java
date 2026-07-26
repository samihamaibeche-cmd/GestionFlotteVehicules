package utils;

import services.GestionFlotte;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class CSVWriter {

    public static void genererRapport(GestionFlotte flotte) {

        try {

            PrintWriter writer = new PrintWriter(new FileWriter("rapport.txt"));

            writer.println("========== RAPPORT DE LA FLOTTE ==========");
            writer.println();
            writer.println("Nombre total de véhicules : " + flotte.nombreVehicules());
            writer.println("Véhicules disponibles : " + flotte.nombreDisponibles());
            writer.println("Véhicules loués : " + flotte.nombreLoues());
            writer.println("Revenu total : " + flotte.getRevenuTotal() + " $");
            writer.println("Kilométrage moyen : " + flotte.kilometrageMoyen() + " km");

            writer.close();

            System.out.println("Rapport généré avec succès : rapport.txt");

        } catch (IOException e) {
            System.out.println("Erreur lors de la génération du rapport.");
        }

    }

}