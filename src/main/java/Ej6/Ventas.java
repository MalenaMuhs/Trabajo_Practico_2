/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ej6;
import java.util.Scanner;
public class Ventas {
    


    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double totalVentas = 0;
        int articulo;

        double[] precios = {
            0,
            7239.99,
            9129.75,
            6899.95,
            13150.89
        };

        System.out.println("VENTAS LENOVO");

        System.out.println("Ingrese el numero del articulo vendido.");
        System.out.println("Ingrese 0 para terminar.");

        do {

            System.out.print("Articulo: ");
            articulo = entrada.nextInt();

            if (articulo >= 1 && articulo <= 4) {

                totalVentas += precios[articulo];

            } else if (articulo != 0) {

                System.out.println("Articulo incorrecto.");

            }

        } while (articulo != 0);

        double comision = totalVentas * 0.06;

        double sueldo = 2000 + comision;

        System.out.println("\nRESULTADOS");

        System.out.printf("Ventas totales: $%.2f%n", totalVentas);

        System.out.printf("Comision: $%.2f%n", comision);

        System.out.printf("Sueldo total: $%.2f%n", sueldo);

        entrada.close();
    }
}

