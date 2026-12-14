/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ej5;


public class PruebaFecha {

    public static void main(String[] args) {

        Fecha fecha1 = new Fecha(5, 21, 2010);

        Fecha fecha2 = new Fecha("junio", 14, 2012);

        Fecha fecha3 = new Fecha(20, "agosto", 2011);

        System.out.println("Fecha 1:");
        fecha1.mostrarFecha();

        System.out.println("\nFecha 2:");
        fecha2.mostrarFecha();

        System.out.println("\nFecha 3:");
        fecha3.mostrarFecha();
    }
}