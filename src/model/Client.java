package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import exceptions.*;

public class Client {

    private String id;
    private String nom;
    private boolean aPermis;
    private List<Location> locations = new ArrayList<>();

    public Client(String id, String nom, boolean aPermis) {
        this.id = id;
        this.nom = nom;
        this.aPermis = aPermis;
    }

    public void louer(Vehicule v, LocalDate debut, LocalDate fin, boolean assurer)
            throws PermisManquantException, VehiculeNonAssurableException, VehiculeIndisponibleException {

        if (!aPermis) {
            throw new PermisManquantException("Client sans permis !");
        }

        if (!v.isDisponible()) {
            throw new VehiculeIndisponibleException("Véhicule déjà loué !");
        }

        if (assurer && !(v instanceof Assurable)) {
            throw new VehiculeNonAssurableException("Non assurable !");
        }

        if (fin.isBefore(debut) || fin.isEqual(debut)) {
            throw new IllegalArgumentException("Dates invalides !");
        }

        Location loc = new Location(debut, fin, v, assurer);

        locations.add(loc);
        v.setDisponible(false);
        v.ajouterLocation(loc);
    }

    public void retournerVehicule(Vehicule v) {

        for (Location loc : locations) {
            if (loc.getVehicule().getImmatriculation().equals(v.getImmatriculation())) {
                locations.remove(loc);
                v.setDisponible(true);
                System.out.println("Véhicule retourné !");
                return;
            }
        }

        System.out.println("Aucune location trouvée !");
    }

    public double getTotalDepenses() {
        double total = 0;
        for (Location l : locations) {
            total += l.getMontantTotal();
        }
        return total;
    }

    public void afficherHistorique() {
        for (Location l : locations) {
            l.afficherFacture();
        }
    }

    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public List<Location> getLocations() {
        return locations;
    }
}