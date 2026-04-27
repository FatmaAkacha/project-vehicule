package model;

public class Camion extends Vehicule {

    private double poidsMax;

    public Camion(String immatriculation, String marque, String modele, double prixBase, double poidsMax) {
        super(immatriculation, marque, modele, prixBase);
        this.poidsMax = poidsMax;
    }

    @Override
    public double calculerPrixLocation(int jours) {
        return prixBase * jours * 1.2;
    }

    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("Poids max: " + poidsMax);
    }
}