
package Ej8;

public class CuentaDeAhorros {

    private static double tasaInteresAnual;
    private double saldoAhorros;

    public CuentaDeAhorros() {
    }
    
    public CuentaDeAhorros(double saldoAhorros) {
        this.saldoAhorros = saldoAhorros;
    }

    public void calcularInteresMensual() {

        double interes = saldoAhorros * tasaInteresAnual / 12;

        saldoAhorros += interes;
    }

    public static void modificarTasaInteres(double nuevaTasa) {

        tasaInteresAnual = nuevaTasa;
    }

    public double getSaldoAhorros() {
        return saldoAhorros;
    }
}
