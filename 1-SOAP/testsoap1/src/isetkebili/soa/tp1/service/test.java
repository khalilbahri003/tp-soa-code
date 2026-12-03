package isetkebili.soa.tp1.service;

public class test {

    public static void main(String[] args) {
        // HelloService et Hello sont les classes générées par wsimport (le stub)
        HelloService service = new HelloService();
        Hello port = service.getHelloPort();

        String msg = port.affichermessage("DSI3");
        System.out.println(msg);   // Bonjour DSI3
    }
}
