
package Ej4;
import java.util.Scanner;

public class PruebaRectangulo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Crear objeto con valores predeterminados
        Rectangulo rectangulo = new Rectangulo();

        int opcion;

        do {

            System.out.println("\n===== MENU RECTANGULO =====");
            System.out.println("1. Establecer longitud");
            System.out.println("2. Establecer anchura");
            System.out.println("3. Mostrar longitud y anchura");
            System.out.println("4. Calcular perimetro");
            System.out.println("5. Calcular area");
            System.out.println("6. Salir");

            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Ingrese la longitud: ");
                    double longitud = sc.nextDouble();

                    rectangulo.setLongitud(longitud);
                    break;

                case 2:
                    System.out.print("Ingrese la anchura: ");
                    double anchura = sc.nextDouble();

                    rectangulo.setAnchura(anchura);
                    break;

                case 3:
                    System.out.println("Longitud: " +
                            rectangulo.getLongitud());

                    System.out.println("Anchura: " +
                            rectangulo.getAnchura());
                    break;

                case 4:
                    System.out.println("Perimetro: " +
                            rectangulo.calcularPerimetro());
                    break;

                case 5:
                    System.out.println("Area: " +
                            rectangulo.calcularArea());
                    break;

                case 6:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }

        } while (opcion != 6);

        sc.close();
    }
}