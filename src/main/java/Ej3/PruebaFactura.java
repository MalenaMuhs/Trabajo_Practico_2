
package Ej3;
import java.util.Scanner;

public class PruebaFactura {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== CREAR FACTURA =====");

        System.out.print("Ingrese el numero de factura: ");
        int numeroFactura = sc.nextInt();

        System.out.print("Ingrese el numero de articulo: ");
        int numeroArticulo = sc.nextInt();

        sc.nextLine();

        System.out.print("Ingrese la descripcion del articulo: ");
        String descripcion = sc.nextLine();

        System.out.print("Ingrese la cantidad: ");
        int cantidad = sc.nextInt();

        System.out.print("Ingrese el precio por articulo: ");
        double precio = sc.nextDouble();

        Factura factura = new Factura(numeroFactura, numeroArticulo, descripcion, cantidad, precio);

        System.out.println("\n===== DATOS DE LA FACTURA =====");

        System.out.println("Numero de factura: " +
                factura.getNumeroFactura());

        System.out.println("Numero de articulo: " +
                factura.getNumeroArticulo());

        System.out.println("Descripcion: " +
                factura.getDescripcion());

        System.out.println("Cantidad: " +
                factura.getCantidad());

        System.out.println("Precio por articulo: $" +
                factura.getPrecioArticulo());
        
        System.out.println("Monto total: $" +
                factura.obtenerMontoFactura());

        sc.close();
    }
}
