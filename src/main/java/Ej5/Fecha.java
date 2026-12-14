package Ej5;

public class Fecha {

    private int mes;
    private int dia;
    private int anio;

    // Constructor 1: recibe tres enteros
    public Fecha(int mes, int dia, int anio) {
        setMes(mes);
        setDia(dia);
        setAnio(anio);
    }

    // Constructor 2: recibe String, int, int
    public Fecha(String mes, int dia, int anio) {
        this(convertirMes(mes), dia, anio);
    }

    // Constructor 3: recibe int, String, int
    public Fecha(int dia, String mes, int anio) {
        this(convertirMes(mes), dia, anio);
    }

   
    private static int convertirMes(String mes) {
        String[] meses = {
            "enero", "febrero", "marzo", "abril",
            "mayo", "junio", "julio", "agosto",
            "septiembre", "octubre", "noviembre", "diciembre"
        };

        for (int i = 0; i < meses.length; i++) {
        if (meses[i].equalsIgnoreCase(mes)) {
            return i + 1;
        }
    }

    System.out.println("Mes incorrecto");
    return 1;
    }

    public int getMes() {
        return mes;
    }

    public int getDia() {
        return dia;
    }

    public int getAnio() {
        return anio;
    }

    public void setMes(int mes) {
        if (mes >= 1 && mes <= 12) {
            this.mes = mes;
        } else {
            System.out.println("Mes inválido");
        }
    }

    public void setDia(int dia) {
        if (dia >= 1 && dia <= 31) {
            this.dia = dia;
        } else {
            System.out.println("Día inválido");
        }
    }

    public void setAnio(int anio) {
        if (anio > 0) {
            this.anio = anio;
        } else {
            System.out.println("Año inválido");
        }
    }

    // Mostrar fecha en tres formatos
    public void mostrarFecha() {

        String[] meses = {
            "Enero", "Febrero", "Marzo", "Abril",
            "Mayo", "Junio", "Julio", "Agosto",
            "Septiembre", "Octubre", "Noviembre", "Diciembre"
        };

        System.out.printf("%02d/%02d/%d%n", mes, dia, anio);

        System.out.println(
                meses[mes - 1] + " " + dia + ", " + anio
        );

        System.out.println(
                dia + " " + meses[mes - 1] + " " + anio
        );
    }
}
