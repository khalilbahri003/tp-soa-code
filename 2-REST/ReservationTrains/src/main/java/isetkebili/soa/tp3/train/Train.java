package isetkebili.soa.tp3.train;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 * Modèle : un train (nom, ville de départ, ville d'arrivée).
 * @XmlRootElement permet de produire du XML / JSON automatiquement.
 */
@XmlRootElement(name = "train")
@XmlAccessorType(XmlAccessType.FIELD)
public class Train {

    private String nom;
    private String villeDepart;
    private String villeArrivee;

    // Constructeur vide OBLIGATOIRE (utilisé par JAXB / JSON)
    public Train() {
    }

    public Train(String nom, String villeDepart, String villeArrivee) {
        this.nom = nom;
        this.villeDepart = villeDepart;
        this.villeArrivee = villeArrivee;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getVilleDepart() {
        return villeDepart;
    }

    public void setVilleDepart(String villeDepart) {
        this.villeDepart = villeDepart;
    }

    public String getVilleArrivee() {
        return villeArrivee;
    }

    public void setVilleArrivee(String villeArrivee) {
        this.villeArrivee = villeArrivee;
    }
}
