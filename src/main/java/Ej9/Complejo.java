package Ej9;


public class Complejo {

    private float parteReal;
    private float parteImaginaria;
    private Complejo resultado;


    public Complejo(float real, float imaginaria) {
        parteReal = real;
        parteImaginaria = imaginaria;
    }

    public Complejo() {
        parteReal = 0;
        parteImaginaria = 0;
    }

    public void sumar(Complejo otro) {

        float real = parteReal + otro.parteReal;
        float imaginaria = parteImaginaria + otro.parteImaginaria;

        resultado = new Complejo(real, imaginaria);
    }

    public void restar(Complejo otro) {

        float real = parteReal - otro.parteReal;
        float imaginaria = parteImaginaria - otro.parteImaginaria;

        resultado = new Complejo(real, imaginaria);
    }

   
    public void imprimir() {

        if (resultado != null) {
            System.out.println("(" + resultado.parteReal + ", " + resultado.parteImaginaria + ")");
        } else {
            System.out.println("(" + parteReal + ", " + parteImaginaria + ")");
        }
    }

    @Override
    public String toString() {
        return "Complejo{" + "parteReal=" + parteReal + ", parteImaginaria=" + parteImaginaria + ", resultado=" + resultado + '}';
    }
    
    
}
