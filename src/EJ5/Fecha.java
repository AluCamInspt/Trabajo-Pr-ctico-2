
package EJ5;

/**
 *
 * @author eilimeic
 */
public class Fecha {

    private int dia;
    private int mes;
    private int anio;
    private String nombreMes;
    private int formato;

public Fecha(int mes, int dia, int anio) {
    this.mes = mes;
    this.dia = dia;
    this.anio = anio;
    formato = 1;
}

public Fecha(String nombreMes, int dia, int anio) {
    this.nombreMes = nombreMes;
    this.dia = dia;
    this.anio = anio;
    formato = 2;
}

public Fecha(int dia, String nombreMes, int anio) {
    this.dia = dia;
    this.nombreMes = nombreMes;
    this.anio = anio;
    formato = 3;
}

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        if (dia >= 1 && dia <= 31) {
            this.dia = dia;
        }
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        if (mes >= 1 && mes <= 12) {
            this.mes = mes;
        }
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        if (anio >= 0) {
            this.anio = anio;
        }
    }

    public String getNombreMes() {
        return nombreMes;
    }

    public void setNombreMes(String nombreMes) {
        this.nombreMes = nombreMes;
    }

    public void mostrarFecha() {

    if (formato == 1) {
        System.out.printf("%02d/%02d/%d%n", mes, dia, anio);
    }
    else if (formato == 2) {
        System.out.println(nombreMes + " " + dia + ", " + anio);
    }
    else if (formato == 3) {
        System.out.println(dia + " " + nombreMes + " " + anio);
    }

}
}
