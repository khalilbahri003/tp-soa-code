package isetkebili.soa.tp1.service;

import javax.jws.WebMethod;
import javax.jws.WebService;

@WebService
public class Hello {

    @WebMethod
    public String affichermessage(String msg) {
        return "Bonjour " + msg;
    }
}
