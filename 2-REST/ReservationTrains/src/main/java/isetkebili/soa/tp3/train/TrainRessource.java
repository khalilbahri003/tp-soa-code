package isetkebili.soa.tp3.train;

import java.util.List;

import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.NotFoundException;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

/**
 * Ressource REST "train" : racine = /train
 *
 *  GET    /train                              -> liste des trains (JSON)
 *  GET    /train/nom/{nom}                    -> un train par son nom (XML)
 *  GET    /train/recherche?villeDepart=..&villeArrivee=..   -> recherche (XML)
 *  GET    /train/rechercheTrain?depart=..&arrivee=..        -> idem (variante de l'énoncé)
 *  POST   /train            (JSON ou XML)     -> ajouter un train
 *  PUT    /train/nom/{nom}  (JSON ou XML)     -> modifier un train
 *  DELETE /train/nom/{nom}                    -> supprimer un train
 */
@Path("/train")
public class TrainRessource {

    private final ReserverTrain data = ReserverTrain.getInstance();

    // ---------- 1) getTrains : liste en JSON ----------
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Train> getTrains() {
        return data.getTrains();
    }

    // ---------- 2) getTrain : /train/nom/{nom} en XML ----------
    @GET
    @Path("/nom/{nom}")
    @Produces(MediaType.APPLICATION_XML)
    public Train getTrain(@PathParam("nom") String nom) {
        Train t = data.getTrainParNom(nom);
        if (t == null) {
            throw new NotFoundException("Train introuvable : " + nom);   // HTTP 404
        }
        return t;
    }

    // ---------- 3) rechercheTrain : critères départ / arrivée en XML ----------
    // {action: recherche|rechercheTrain} = le chemin accepte "recherche" ET "rechercheTrain"
    // (l'énoncé du TP utilise les deux écritures)
    @GET
    @Path("/{action: recherche|rechercheTrain}")
    @Produces(MediaType.APPLICATION_XML)
    public ListeTrains rechercheTrain(@QueryParam("villeDepart") String villeDepart,
                                      @QueryParam("villeArrivee") String villeArrivee,
                                      @QueryParam("depart") String depart,
                                      @QueryParam("arrivee") String arrivee) {
        // on accepte les deux noms de paramètres : villeDepart/villeArrivee OU depart/arrivee
        String d = (villeDepart != null) ? villeDepart : depart;
        String a = (villeArrivee != null) ? villeArrivee : arrivee;
        return new ListeTrains(data.rechercher(d, a));
    }

    // ---------- CRUD (bonus) ----------
    @POST
    @Consumes({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
    @Produces(MediaType.APPLICATION_JSON)
    public Response ajouterTrain(Train train) {
        if (train == null || train.getNom() == null || train.getNom().trim().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Nom du train obligatoire").build();
        }
        if (!data.ajouter(train)) {
            return Response.status(Response.Status.CONFLICT).entity("Ce train existe déjà").build();
        }
        return Response.status(Response.Status.CREATED).entity(train).build();   // HTTP 201
    }

    @PUT
    @Path("/nom/{nom}")
    @Consumes({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
    public Response modifierTrain(@PathParam("nom") String nom, Train train) {
        if (!data.modifier(nom, train)) {
            throw new NotFoundException("Train introuvable : " + nom);
        }
        return Response.ok(data.getTrainParNom(nom), MediaType.APPLICATION_JSON).build();
    }

    @DELETE
    @Path("/nom/{nom}")
    public Response supprimerTrain(@PathParam("nom") String nom) {
        if (!data.supprimer(nom)) {
            throw new NotFoundException("Train introuvable : " + nom);
        }
        return Response.noContent().build();   // HTTP 204
    }
}
