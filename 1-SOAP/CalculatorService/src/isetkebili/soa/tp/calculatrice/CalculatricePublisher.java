package isetkebili.soa.tp.calculatrice;

import javax.xml.ws.Endpoint;

public class CalculatricePublisher {

    public static void main(String[] args) {
        // Port 8081 pour ne pas entrer en conflit avec le service Hello (8080)
        String url = "http://localhost:8081/calculatrice";
        Endpoint.publish(url, new Calculatrice());

        System.out.println("Service Calculatrice publié à : " + url);
        System.out.println("WSDL disponible à : " + url + "?wsdl");
    }
}
