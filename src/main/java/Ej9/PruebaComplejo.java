
package Ej9;


public class PruebaComplejo {

    public static void main(String[] args) {

        Complejo numero1 = new Complejo(5, 3);
        Complejo numero2 = new Complejo(2, 4);

        System.out.println("Numero 1:");
        numero1.imprimir();
        System.out.println("Numero 2:");
        numero2.imprimir();

     
        numero1.sumar(numero2);
        System.out.println("\nResultado de la suma:");
        numero1.imprimir();

        numero1.restar(numero2);
        System.out.println("\nResultado de la resta:");
        numero1.imprimir();
    }
}



