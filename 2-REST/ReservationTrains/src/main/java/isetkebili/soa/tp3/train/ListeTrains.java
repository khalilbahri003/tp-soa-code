package isetkebili.soa.tp3.train;

import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

/**
 * Enveloppe pour renvoyer une LISTE de trains en XML :
 * <trains><train>...</train><train>...</train></trains>
 */
@XmlRootElement(name = "trains")
@XmlAccessorType(XmlAccessType.FIELD)
public class ListeTrains {

    @XmlElement(name = "train")
    private List<Train> trains = new ArrayList<Train>();

    public ListeTrains() {
    }

    public ListeTrains(List<Train> trains) {
        this.trains = trains;
    }

    public List<Train> getTrains() {
        return trains;
    }

    public void setTrains(List<Train> trains) {
        this.trains = trains;
    }
}
