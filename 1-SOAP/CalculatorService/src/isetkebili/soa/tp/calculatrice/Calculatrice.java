package isetkebili.soa.tp.calculatrice;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;

@WebService
public class Calculatrice {

    @WebMethod
    public double addition(@WebParam(name = "a") double a, @WebParam(name = "b") double b) {
        return a + b;
    }

    @WebMethod
    public double soustraction(@WebParam(name = "a") double a, @WebParam(name = "b") double b) {
        return a - b;
    }

    @WebMethod
    public double multiplication(@WebParam(name = "a") double a, @WebParam(name = "b") double b) {
        return a * b;
    }

    @WebMethod
    public double division(@WebParam(name = "a") double a, @WebParam(name = "b") double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division par zéro impossible");
        }
        return a / b;
    }
}
