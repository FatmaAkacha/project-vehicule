package model;

public class Voiture extends Vehicule implements Assurable {

    private int nombrePortes;

    public Voiture(String immatriculation, String marque, String modele, double prixBase, int nombrePortes) {
        super(immatriculation, marque, modele, prixBase);
        this.nombrePortes = nombrePortes;
    }

    @Override
    public double calculerPrixLocation(int jours) {
        return prixBase * jours;
    }

    @Override
    public double calculerPrime() {
        return 10;
    }

    @Override
    public boolean estAssurable() {
        return nombrePortes >= 4;
    }

    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("Nombre de portes: " + nombrePortes);
    }
}