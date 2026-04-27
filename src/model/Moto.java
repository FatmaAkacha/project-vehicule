package model;

public class Moto extends Vehicule implements Assurable {

    private int cylindree;

    public Moto(String immatriculation, String marque, String modele, double prixBase, int cylindree) {
        super(immatriculation, marque, modele, prixBase);
        this.cylindree = cylindree;
    }

    @Override
    public double calculerPrixLocation(int jours) {
        return prixBase * jours * 0.9;
    }

    @Override
    public double calculerPrime() {
        return 8;
    }

    @Override
    public boolean estAssurable() {
        return cylindree <= 125;
    }

    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("Cylindrée: " + cylindree);
    }
}