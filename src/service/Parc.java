package service;

import model.Vehicule;
import java.util.ArrayList;
import java.util.List;

public class Parc<T extends Vehicule> {

    private List<T> listeVehicules = new ArrayList<>();

    public void ajouter(T v) {
        listeVehicules.add(v);
    }

    public T trouver(String immatriculation) {
        for (T v : listeVehicules) {
            if (v.getImmatriculation().equals(immatriculation)) {
                return v;
            }
        }
        return null;
    }

    public List<T> vehiculesDisponibles() {
        List<T> res = new ArrayList<>();
        for (T v : listeVehicules) {
            if (v.isDisponible()) {
                res.add(v);
            }
        }
        return res;
    }

    public List<T> trierParPrix() {
        List<T> list = new ArrayList<>(listeVehicules);
        list.sort((a, b) -> Double.compare(a.getPrixBase(), b.getPrixBase()));
        return list;
    }

    public void afficherTous() {
        for (T v : listeVehicules) {
            v.afficherInfos();
        }
    }
}