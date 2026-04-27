import model.*;
import service.Parc;
import exceptions.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    static Parc<Vehicule> parc = new Parc<>();
    static List<Client> clients = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choix;

        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Ajouter un véhicule");
            System.out.println("2. Afficher les véhicules");
            System.out.println("3. Ajouter un client");
            System.out.println("4. Louer un véhicule");
            System.out.println("5. Retourner un véhicule");
            System.out.println("6. Afficher les locations");
            System.out.println("7. Afficher dépenses");
            System.out.println("0. Quitter");
            System.out.print("Choix: ");

            choix = lireInt(sc);

            switch (choix) {

                case 1 -> ajouterVehicule(sc);

                case 2 -> parc.afficherTous();

                case 3 -> ajouterClient(sc);

                case 4 -> louerVehicule(sc);

                case 5 -> retournerVehicule(sc);

                case 6 -> afficherLocations();

                case 7 -> afficherDepenses();

                case 0 -> System.out.println("Au revoir !");

                default -> System.out.println("Choix invalide !");
            }

        } while (choix != 0);
    }

    // =========================
    // AJOUT VEHICULE
    // =========================
    static void ajouterVehicule(Scanner sc) {

        System.out.println("Type véhicule (1: Voiture, 2: Moto, 3: Camion)");
        int type = lireInt(sc);

        System.out.print("Immatriculation: ");
        String imm = sc.next();

        System.out.print("Marque: ");
        String marque = sc.next();

        System.out.print("Modèle: ");
        String modele = sc.next();

        System.out.print("Prix base: ");
        double prix = lireDouble(sc);

        Vehicule v = null;

        switch (type) {

            case 1 -> {
                System.out.print("Nombre de portes: ");
                int portes = lireInt(sc);
                v = new Voiture(imm, marque, modele, prix, portes);
            }

            case 2 -> {
                System.out.print("Cylindrée: ");
                int cyl = lireInt(sc);
                v = new Moto(imm, marque, modele, prix, cyl);
            }

            case 3 -> {
                System.out.print("Poids max: ");
                double poids = lireDouble(sc);
                v = new Camion(imm, marque, modele, prix, poids);
            }

            default -> System.out.println("Type invalide !");
        }

        if (v != null) {
            parc.ajouter(v);
            System.out.println("Véhicule ajouté !");
        }
    }

    // =========================
    // AJOUT CLIENT
    // =========================
    static void ajouterClient(Scanner sc) {

        System.out.print("ID: ");
        String id = sc.next();

        System.out.print("Nom: ");
        String nom = sc.next();

        System.out.print("A permis (true/false): ");
        boolean permis = sc.nextBoolean();

        clients.add(new Client(id, nom, permis));

        System.out.println("✔ Client ajouté !");
    }

    // =========================
    // LOCATION
    // =========================
    static void louerVehicule(Scanner sc) {

        try {
            System.out.print("ID client: ");
            String id = sc.next();

            Client client = trouverClient(id);

            System.out.print("Immatriculation véhicule: ");
            String imm = sc.next();

            Vehicule v = parc.trouver(imm);

            if (v == null) {
                System.out.println("Véhicule introuvable !");
                return;
            }

            System.out.print("Date début (YYYY-MM-DD): ");
            LocalDate debut = LocalDate.parse(sc.next());

            System.out.print("Date fin (YYYY-MM-DD): ");
            LocalDate fin = LocalDate.parse(sc.next());

            if (fin.isBefore(debut) || fin.isEqual(debut)) {
                System.out.println("Dates invalides !");
                return;
            }

            System.out.print("Assurance (true/false): ");
            boolean assurance = sc.nextBoolean();

            client.louer(v, debut, fin, assurance);

            System.out.println("Location effectuée !");

        } catch (PermisManquantException |
                 VehiculeNonAssurableException |
                 VehiculeIndisponibleException e) {

            System.out.println("Erreur: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Erreur inattendue !");
        }
    }

    // =========================
    // RETOUR VEHICULE
    // =========================
    static void retournerVehicule(Scanner sc) {

        System.out.print("ID client: ");
        String id = sc.next();

        Client client = trouverClient(id);

        System.out.print("Immatriculation: ");
        String imm = sc.next();

        Vehicule v = parc.trouver(imm);

        if (v == null) {
            System.out.println("Véhicule introuvable !");
            return;
        }

        client.retournerVehicule(v);

        System.out.println(" Retour effectué !");
    }

    // =========================
    // AFFICHER LOCATIONS
    // =========================
    static void afficherLocations() {

        for (Client c : clients) {
            System.out.println("\n===== Client: " + c.getNom() + " =====");
            c.afficherHistorique();
        }
    }

    // =========================
    // DEPENSES
    // =========================
    static void afficherDepenses() {

        System.out.println("\n===== DÉPENSES =====");

        for (Client c : clients) {
            System.out.println(c.getNom() + " -> " + c.getTotalDepenses() + " DT");
        }
    }

    // =========================
    // HELPERS SAFE INPUT
    // =========================
    static int lireInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("Veuillez entrer un entier !");
            sc.next();
        }
        return sc.nextInt();
    }

    static double lireDouble(Scanner sc) {
        while (!sc.hasNextDouble()) {
            System.out.println("Veuillez entrer un nombre !");
            sc.next();
        }
        return sc.nextDouble();
    }

    static Client trouverClient(String id) {

        for (Client c : clients) {
            if (c.getId().equals(id)) {
                return c;
            }
        }

        throw new RuntimeException("Client introuvable !");
    }
}