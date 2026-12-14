
package Ej2;

import java.util.Scanner;

public class PruebaCuenta {
   public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("CREAR CUENTA BANCARIA");

        System.out.print("Ingrese el saldo inicial: ");
        double saldo = sc.nextDouble();

        while (saldo < 0) {
            System.out.println("El saldo no puede ser negativo.");
            System.out.print("Ingrese nuevamente el saldo: ");
            saldo = sc.nextDouble();
        }

        System.out.print("Ingrese el tipo de interes (%): ");
        double interes = sc.nextDouble();

        while (interes < 0) {
            System.out.println("El interes no puede ser negativo.");
            System.out.print("Ingrese nuevamente el interes: ");
            interes = sc.nextDouble();
        }

        CuentaBancaria cuenta = new CuentaBancaria(interes, saldo);

        int opcion;

        do {

            System.out.println("\n===== MENU BANCARIO =====");
            System.out.println("1. Establecer tipo de interes");
            System.out.println("2. Ingresar dinero");
            System.out.println("3. Retirar dinero");
            System.out.println("4. Consultar saldo actual");
            System.out.println("5. Abonar intereses");
            System.out.println("6. Salir");

            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Ingrese el nuevo interes (%): ");
                    double nuevoInteres = sc.nextDouble();

                    cuenta.setTipoInteres(nuevoInteres);

                    System.out.println("Tipo de interes actualizado.");
                    break;

                case 2:
                    System.out.print("Ingrese el monto a depositar: ");
                    double ingreso = sc.nextDouble();

                    cuenta.ingresarDinero(ingreso);
                    break;

                case 3:
                    System.out.print("Ingrese el monto a retirar: ");
                    double retiro = sc.nextDouble();

                    cuenta.retirarDinero(retiro);
                    break;

                case 4:
                    System.out.println("Saldo actual: $" +
                            cuenta.saldoActual());
                    break;

                case 5:
                    cuenta.abonarIntereses();

                    System.out.println("Nuevo saldo: $" +
                            cuenta.saldoActual());
                    break;

                case 6:
                    System.out.println("Gracias por utilizar el sistema.");
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }

        } while (opcion != 6);

        sc.close();
    }
}
