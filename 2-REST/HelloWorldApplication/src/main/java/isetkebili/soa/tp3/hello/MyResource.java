package isetkebili.soa.tp3.hello;

import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.UriInfo;

/**
 * URL : http://localhost:8080/HelloWorldApplication/webapi/Helloworld
 */
@Path("Helloworld")
public class MyResource {

    @Context
    private UriInfo context;

    /** Requête HTTP GET -> renvoie du HTML */
    @GET
    @Produces(MediaType.TEXT_HTML)
    public String getHtml() {
        return "<html><body><h1>Hello World!</h1></body></html>";
    }

    /** Requête HTTP PUT -> (rien à faire dans ce TP) */
    @PUT
    @Consumes(MediaType.TEXT_HTML)
    public void putHtml(String content) {
    }
}
