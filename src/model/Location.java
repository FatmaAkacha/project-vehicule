package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Location {

    private LocalDate dateDebut;
    private LocalDate dateFin;
    private Vehicule vehicule;
    private boolean estAssure;

    public Location(LocalDate dateDebut, LocalDate dateFin, Vehicule vehicule, boolean estAssure) {
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.vehicule = vehicule;
        this.estAssure = estAssure;
    }

    public Vehicule getVehicule() {
        return vehicule;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public int dureeEnJours() {
        return (int) ChronoUnit.DAYS.between(dateDebut, dateFin);
    }

    public double getMontantTotal() {
        int jours = dureeEnJours();
        double total = vehicule.calculerPrixLocation(jours);

        if (estAssure && vehicule instanceof Assurable) {
            total += ((Assurable) vehicule).calculerPrime() * jours;
        }

        return total;
    }

    public void afficherFacture() {
        System.out.println("===== FACTURE =====");
        vehicule.afficherInfos();

        int jours = dureeEnJours();
        double prix = vehicule.calculerPrixLocation(jours);

        double assurance = 0;
        if (estAssure && vehicule instanceof Assurable) {
            assurance = ((Assurable) vehicule).calculerPrime() * jours;
        }

        System.out.println("Jours: " + jours);
        System.out.println("Total: " + (prix + assurance));
    }
}