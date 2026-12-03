package isetkebili.soa.tp3.train;

import javax.ws.rs.ApplicationPath;

import org.glassfish.jersey.server.ResourceConfig;

/**
 * Toutes les ressources sont sous /webresources/...
 * URL complète : http://localhost:8080/Train/webresources/train
 */
@ApplicationPath("webresources")
public class MyApplication extends ResourceConfig {

    public MyApplication() {
        packages("isetkebili.soa.tp3.train");
    }
}
