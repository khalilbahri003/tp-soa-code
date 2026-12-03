package isetkebili.soa.tp3.hello;

import java.util.Locale;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

/**
 * Convertisseur de monnaie Dinar (TND) <-> Euro (EUR)
 *
 * Exemples :
 *   http://localhost:8080/HelloWorldApplication/webapi/convertisseur/dinar-euro/100
 *   http://localhost:8080/HelloWorldApplication/webapi/convertisseur/euro-dinar/30
 */
@Path("convertisseur")
public class ConvertisseurResource {

    // Taux FIXE d'exemple pour le TP : 1 TND = 0.30 EUR  (change-le si ton prof donne un autre taux)
    private static final double TAUX_DINAR_EURO = 0.30;

    @GET
    @Path("dinar-euro/{montant}")
    @Produces(MediaType.TEXT_PLAIN)
    public String dinarVersEuro(@PathParam("montant") double montant) {
        double euro = montant * TAUX_DINAR_EURO;
        return String.format(Locale.US, "%.2f TND = %.2f EUR", montant, euro);
    }

    @GET
    @Path("euro-dinar/{montant}")
    @Produces(MediaType.TEXT_PLAIN)
    public String euroVersDinar(@PathParam("montant") double montant) {
        double dinar = montant / TAUX_DINAR_EURO;
        return String.format(Locale.US, "%.2f EUR = %.2f TND", montant, dinar);
    }
}
