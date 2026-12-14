/*
 Cree una clase llamada Empleado, que incluya tres variables de instancia: el nombre (String), un apellido (String) y un salario mensual (double). 
Su clase debe tener un constructor que inicialice las tres variables de instancia. Proporcione los métodos get y set para cada variable de instancia. 
Si el salario mensual no es positivo, no establezca su valor. Escriba una aplicación de prueba llamada PruebaEmpleado, que demuestre las capacidades de la clase Empleado. 
Cree dos objetos Empleado y muestre el salario anual de cada objeto. Después, proporcione a cada Empleado un aumento del 10% y muestre el salario anual de cada Empleado otra vez.
 */
package Ej1;
public class Empleado {
  private String nombre;
  private String apellido;
  private double SalarioMensual;

    public Empleado() {
    }

    public Empleado(String nombre, String apellido, double SalarioMensual) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.SalarioMensual = SalarioMensual;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public double getSalarioMensual() {
        return SalarioMensual;
    }

    public void setSalarioMensual(double SalarioMensual) {
        this.SalarioMensual = SalarioMensual;
    }
  
}
