
package Ej7;

import java.util.Scanner;

public class MatrizVentas {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double[][] ventas = new double[5][4];

        int vendedor;
        int producto;
        double importe;

        System.out.println("VENTAS DEL MES");
        System.out.println("Ingrese 0 como vendedor para terminar.");

        while (true) {

            System.out.print("\nNumero de vendedor (1-4): ");
            vendedor = entrada.nextInt();

            if (vendedor == 0) {
                break;
            }

            System.out.print("Numero de producto (1-5): ");
            producto = entrada.nextInt();

            System.out.print("Importe vendido: ");
            importe = entrada.nextDouble();

            if (vendedor >= 1 && vendedor <= 4 &&
                producto >= 1 && producto <= 5 &&
                importe >= 0) {

                ventas[producto - 1][vendedor - 1] += importe;

            } else {

                System.out.println("Datos incorrectos.");
            }
        }

        // Mostrar tabla
        System.out.println("\nRESUMEN DE VENTAS");

        System.out.printf("%-12s", "Producto");

        for (int i = 1; i <= 4; i++) {
            System.out.printf("%12s", "Vendedor " + i);
        }

        System.out.printf("%12s%n", "Total");

        double[] totalVendedores = new double[4];

        // Recorrer productos
        for (int i = 0; i < 5; i++) {

            double totalProducto = 0;

            System.out.printf("%-12s", "Producto " + (i + 1));

            // Recorrer vendedores
            for (int j = 0; j < 4; j++) {

                System.out.printf("%12.2f", ventas[i][j]);

                totalProducto += ventas[i][j];

                totalVendedores[j] += ventas[i][j];
            }

            System.out.printf("%12.2f%n", totalProducto);
        }

        // Mostrar totales por vendedor
        System.out.printf("%-12s", "Total");

        double totalGeneral = 0;

        for (int j = 0; j < 4; j++) {

            System.out.printf("%12.2f", totalVendedores[j]);

            totalGeneral += totalVendedores[j];
        }

        System.out.printf("%12.2f%n", totalGeneral);

        entrada.close();
    }
}
