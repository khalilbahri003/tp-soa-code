package isetkebili.soa.tp3.hello;

import javax.ws.rs.ApplicationPath;

import org.glassfish.jersey.server.ResourceConfig;

/**
 * Point d'entrée JAX-RS : toutes les ressources seront sous /webapi/...
 */
@ApplicationPath("webapi")
public class MyApplication extends ResourceConfig {

    public MyApplication() {
        // Jersey scanne ce package pour trouver les classes annotées @Path
        packages("isetkebili.soa.tp3.hello");
    }
}
