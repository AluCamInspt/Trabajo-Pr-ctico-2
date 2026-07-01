package EJ8;

/**
 *
 * @author eilimeic
 */
public class CuentaDeAhorros {

    private static double tasalnteresAnual;
    private double saldoAhorros;

    public CuentaDeAhorros(double saldoAhorros) {
        this.saldoAhorros = saldoAhorros;
    }

    public void calcularlnteresMensual() {
        saldoAhorros += saldoAhorros * (tasalnteresAnual / 12);
    }

    public double getSaldoAhorros() {
        return saldoAhorros;
    }

    public void setSaldoAhorros(double saldoAhorros) {
        this.saldoAhorros = saldoAhorros;
    }

    public static double getTasalnteresAnual() {
        return tasalnteresAnual;
    }

    public static void modificarTasaInteres(double nuevaTasa) {
        tasalnteresAnual = nuevaTasa;
    }

}
