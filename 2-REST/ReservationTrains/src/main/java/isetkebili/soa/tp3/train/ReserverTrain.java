package isetkebili.soa.tp3.train;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * "Persistance" des données du service (en mémoire).
 *
 * Pourquoi un singleton ? Jersey crée une NOUVELLE instance de TrainRessource
 * à chaque requête HTTP : les données doivent donc vivre ailleurs (ici, static).
 */
public class ReserverTrain {

    private static final ReserverTrain INSTANCE = new ReserverTrain();

    private final List<Train> trains = new CopyOnWriteArrayList<Train>();

    private ReserverTrain() {
        // Données de départ
        trains.add(new Train("TR1", "Tunis", "Sousse"));
        trains.add(new Train("TR2", "Tunis", "Sfax"));
        trains.add(new Train("TR3", "Sousse", "Sfax"));
        trains.add(new Train("TR4", "Tunis", "Sousse"));
        trains.add(new Train("TR5", "Sfax", "Gabes"));
    }

    public static ReserverTrain getInstance() {
        return INSTANCE;
    }

    /** Tous les trains */
    public List<Train> getTrains() {
        return new ArrayList<Train>(trains);
    }

    /** Un train par son nom (null si introuvable) */
    public Train getTrainParNom(String nom) {
        for (Train t : trains) {
            if (t.getNom().equalsIgnoreCase(nom)) {
                return t;
            }
        }
        return null;
    }

    /** Recherche par ville de départ et/ou d'arrivée (un critère vide est ignoré) */
    public List<Train> rechercher(String villeDepart, String villeArrivee) {
        List<Train> resultat = new ArrayList<Train>();
        for (Train t : trains) {
            boolean departOk = villeDepart == null || villeDepart.trim().isEmpty()
                    || t.getVilleDepart().equalsIgnoreCase(villeDepart.trim());
            boolean arriveeOk = villeArrivee == null || villeArrivee.trim().isEmpty()
                    || t.getVilleArrivee().equalsIgnoreCase(villeArrivee.trim());
            if (departOk && arriveeOk) {
                resultat.add(t);
            }
        }
        return resultat;
    }

    /** Create : false si un train avec ce nom existe déjà */
    public boolean ajouter(Train train) {
        if (getTrainParNom(train.getNom()) != null) {
            return false;
        }
        trains.add(train);
        return true;
    }

    /** Update : false si le train n'existe pas */
    public boolean modifier(String nom, Train nouveau) {
        Train existant = getTrainParNom(nom);
        if (existant == null) {
            return false;
        }
        existant.setVilleDepart(nouveau.getVilleDepart());
        existant.setVilleArrivee(nouveau.getVilleArrivee());
        return true;
    }

    /** Delete : false si le train n'existe pas */
    public boolean supprimer(String nom) {
        Train existant = getTrainParNom(nom);
        return existant != null && trains.remove(existant);
    }
}
