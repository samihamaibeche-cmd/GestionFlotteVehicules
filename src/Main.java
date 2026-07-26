import services.GestionFlotte;
import utils.CSVReader;
import utils.CSVWriter;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        GestionFlotte flotte = new GestionFlotte();

        // Charger les véhicules depuis le fichier CSV
        CSVReader.chargerVehicules("data/vehicules.csv", flotte);

        System.out.println("Nombre de véhicules chargés : " + flotte.nombreVehicules());

        int choix;

        do {

            System.out.println("\n======================================");
            System.out.println("     GESTION DE FLOTTE DE VEHICULES");
            System.out.println("======================================");
            System.out.println("1. Afficher tous les véhicules");
            System.out.println("2. Rechercher un véhicule");
            System.out.println("3. Louer un véhicule");
            System.out.println("4. Retourner un véhicule");
            System.out.println("5. Nombre total de véhicules");
            System.out.println("6. Afficher les statistiques");
            System.out.println("7. Générer le rapport");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");

            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 1:
                    flotte.afficherVehicules();
                    break;

                case 2:
                    System.out.print("Entrer l'ID du véhicule : ");
                    String idRecherche = sc.nextLine();

                    if (flotte.rechercherVehicule(idRecherche) != null) {
                        System.out.println("\nVéhicule trouvé :");
                        System.out.println(flotte.rechercherVehicule(idRecherche));
                    } else {
                        System.out.println("Véhicule introuvable.");
                    }
                    break;

                case 3:
                    System.out.print("Entrer l'ID du véhicule à louer : ");
                    String idLocation = sc.nextLine();
                    flotte.louerVehicule(idLocation);
                    break;

                case 4:
                    System.out.print("Entrer l'ID du véhicule à retourner : ");
                    String idRetour = sc.nextLine();
                    flotte.retournerVehicule(idRetour);
                    break;

                case 5:
                    System.out.println("\nNombre total de véhicules : "
                            + flotte.nombreVehicules());
                    break;

                case 6:
                    flotte.afficherStatistiques();
                    break;

                case 7:
                    CSVWriter.genererRapport(flotte);
                    break;

                case 0:
                    System.out.println("\nMerci d'avoir utilisé l'application.");
                    break;

                default:
                    System.out.println("\nChoix invalide !");
            }

        } while (choix != 0);

        sc.close();
    }
}