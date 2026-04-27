package model;

import java.util.ArrayList;
import java.util.List;

public abstract class Vehicule {

    protected String immatriculation;
    protected String marque;
    protected String modele;
    protected double prixBase;
    protected boolean disponible = true;

    protected List<Location> historique = new ArrayList<>();

    public Vehicule(String immatriculation, String marque, String modele, double prixBase) {
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.modele = modele;
        this.prixBase = prixBase;
    }

    public abstract double calculerPrixLocation(int jours);

    public void afficherInfos() {
        System.out.println("Immatriculation: " + immatriculation);
        System.out.println("Marque: " + marque);
        System.out.println("Modèle: " + modele);
        System.out.println("Prix base: " + prixBase);
        System.out.println("Disponible: " + disponible);
    }

    public void ajouterLocation(Location l) {
        historique.add(l);
    }

    public List<Location> getHistorique() {
        return historique;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public String getImmatriculation() {
        return immatriculation;
    }

    public double getPrixBase() {
        return prixBase;
    }
}