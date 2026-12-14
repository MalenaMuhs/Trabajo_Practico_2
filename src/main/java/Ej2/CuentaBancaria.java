
package Ej2;

public class CuentaBancaria {
    private double tipoInteres;
    private double saldo;

    public CuentaBancaria() {
    }

    public CuentaBancaria(double tipoInteres, double saldo) {
        this.tipoInteres = tipoInteres;
        this.saldo = saldo;
    }

    public double getTipoInteres() {
        return tipoInteres;
    }

    public void setTipoInteres(double tipoInteres) {
        this.tipoInteres = tipoInteres;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    
    //METODOS
    public void ingresarDinero(double monto) {
        if (monto > 0) {
            saldo = saldo + monto;
            System.out.println("Ingreso realizado correctamente.");
        } else {
            System.out.println("El monto debe ser positivo.");
        }
    }

    public void retirarDinero(double monto) {

        if (monto > saldo) {
            System.out.println("El monto a retirar excede el saldo de la cuenta.");
        } else if (monto <= 0) {
            System.out.println("El monto debe ser positivo.");
        } else {
            saldo = saldo - monto;
            System.out.println("Retiro realizado correctamente.");
        }
    }

     public double saldoActual() {
        return saldo;
    }
      
    public void abonarIntereses() {
        saldo = saldo + (saldo * tipoInteres / 100);
        System.out.println("Intereses abonados correctamente.");
    }
}
