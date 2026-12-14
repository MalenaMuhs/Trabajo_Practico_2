
package Ej1;
public class PruebaEmpleado {
      public static void main(String[] args) {

        // Crear dos empleados
        Empleado empleado1 = new Empleado("Juan", "Perez", 500000);
        Empleado empleado2 = new Empleado("Maria", "Lopez", 700000);

        // Mostrar salarios anuales
        System.out.println("SALARIOS ANUALES");

        System.out.println(empleado1.getNombre() + " " +
                empleado1.getApellido() + ": $" +
                empleado2.getSalarioMensual() * 12);

        System.out.println(empleado2.getNombre() + " " +
                empleado2.getApellido() + ": $" +
                empleado2.getSalarioMensual() * 12);

        // Aumento del 10%
        empleado1.setSalarioMensual(
                empleado1.getSalarioMensual() * 1.10);

        empleado2.setSalarioMensual(
                empleado2.getSalarioMensual() * 1.10);

        // Mostrar salarios anuales actualizados
        System.out.println("\nSALARIOS ANUALES CON AUMENTO DEL 10%");

        System.out.println(empleado1.getNombre() + " " +
                empleado1.getApellido() + ": $" +
                empleado1.getSalarioMensual() * 12);

        System.out.println(empleado2.getNombre() + " " +
                empleado2.getApellido() + ": $" +
                empleado2.getSalarioMensual() * 12);
    }
}
