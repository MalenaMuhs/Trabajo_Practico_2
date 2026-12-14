
package Ej8;

public class PruebaCuentaDeAhorros {

    public static void main(String[] args) {

        CuentaDeAhorros ahorrador1 =
            new CuentaDeAhorros(20000);

        CuentaDeAhorros ahorrador2 =
            new CuentaDeAhorros(30000);

        CuentaDeAhorros.modificarTasaInteres(0.04);//tasa del 4%

        for (int mes = 1; mes <= 12; mes++) {

            ahorrador1.calcularInteresMensual();

            ahorrador2.calcularInteresMensual();

            System.out.println("Mes " + mes);

            System.out.printf("Ahorrador 1: $%.2f%n",
                ahorrador1.getSaldoAhorros());

            System.out.printf("Ahorrador 2: $%.2f%n",
                ahorrador2.getSaldoAhorros());
        }

   
        CuentaDeAhorros.modificarTasaInteres(0.05);//tasa al 5%


        ahorrador1.calcularInteresMensual();

        ahorrador2.calcularInteresMensual();

        System.out.println("\nSiguiente mes con tasa del 5%");

        System.out.printf("Ahorrador 1: $%.2f%n",
            ahorrador1.getSaldoAhorros());

        System.out.printf("Ahorrador 2: $%.2f%n",
            ahorrador2.getSaldoAhorros());
    }
}
