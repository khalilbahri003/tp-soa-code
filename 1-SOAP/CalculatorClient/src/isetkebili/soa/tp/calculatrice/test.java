package isetkebili.soa.tp.calculatrice;

public class test {

    public static void main(String[] args) {
        // CalculatriceService et Calculatrice sont générées par wsimport (le stub)
        CalculatriceService service = new CalculatriceService();
        Calculatrice calc = service.getCalculatricePort();

        System.out.println("10 + 5 = " + calc.addition(10, 5));
        System.out.println("10 - 5 = " + calc.soustraction(10, 5));
        System.out.println("10 * 5 = " + calc.multiplication(10, 5));
        System.out.println("10 / 5 = " + calc.division(10, 5));

        try {
            calc.division(10, 0);
        } catch (Exception e) {
            System.out.println("10 / 0 -> erreur du serveur : " + e.getMessage());
        }
    }
}
