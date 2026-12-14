
package Ej4;

public class Rectangulo {
  
    private double longitud = 1;
    private double anchura = 1;

    public Rectangulo() {
    }
   
    public double getLongitud() {
        return longitud;
    }

    public void setLongitud(double longitud) {
        if (longitud > 0.0 && longitud < 20.0) {
            this.longitud = longitud;
        } else {
            System.out.println("La longitud debe ser mayor a 0 y menor a 20.");
        }
    }

     public double getAnchura() {
        return anchura;
    }
     
    public void setAnchura(double anchura) {
        if (anchura > 0.0 && anchura < 20.0) {
            this.anchura = anchura;
        } else {
            System.out.println("La anchura debe ser mayor a 0 y menor a 20.");
        }
    }

    public double calcularPerimetro() {
        return 2 * (longitud + anchura);
    }

    public double calcularArea() {
        return longitud * anchura;
    }
}
