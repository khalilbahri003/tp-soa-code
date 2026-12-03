package isetkebili.soa.tp1.service;

import javax.xml.ws.Endpoint;

public class ServicePublisher {

    public static void main(String[] args) {
        String url = "http://localhost:8080/helloservice";
        Endpoint.publish(url, new Hello());

        System.out.println("Service web publié à : " + url);
        System.out.println("WSDL disponible à : " + url + "?wsdl");
    }
}
