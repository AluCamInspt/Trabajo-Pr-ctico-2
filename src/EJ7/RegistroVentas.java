package EJ7;

/**
 *
 * @author Camila
 */

public class RegistroVentas {

    private double[][] ventas;
    private static final int FILAS_PRODUCTOS = 5;
    private static final int COLUMNAS_VENDEDORES = 4;

    public RegistroVentas() {
        this.ventas = new double[FILAS_PRODUCTOS][COLUMNAS_VENDEDORES];
    }

    public void registrarNota(int numeroVendedor, int numeroProducto, double valorTotalProd) {
        if ((numeroVendedor >= 1 && numeroVendedor <= COLUMNAS_VENDEDORES)
                && (numeroProducto >= 1 && numeroProducto <= FILAS_PRODUCTOS)) {
            this.ventas[numeroProducto - 1][numeroVendedor - 1] += valorTotalProd;
        } else {
            System.out.println("Error: Datos de notas fuera de rango permitido");
        }
    }

    public void mostrarTablaResumen() {
        System.out.println("\n================================== RESUMEN TABULAR DE VENTAS ==================================");
        System.out.printf("%-12s%-14s%-14s%-14s%-14s| %s\n", "Producto", "Vendedor 1", "Vendedor 2", "Vendedor 3", "Vendedor 4", "TOTAL PROD");
        System.out.println("-----------------------------------------------------------------------------------------------");

        double[] totalesVendedores = new double[COLUMNAS_VENDEDORES];

        for (int i = 0; i < FILAS_PRODUCTOS; i++) {
            double totalFilaProducto = 0.0;

            System.out.printf("Prod %d      ", (i + 1));

            for (int j = 0; j < COLUMNAS_VENDEDORES; j++) {
                double valorVenta = this.ventas[i][j];
                System.out.printf("$%-13.2f", valorVenta);
                totalFilaProducto += valorVenta;
                totalesVendedores[j] += valorVenta;
            }
            System.out.printf("| $%.2f\n", totalFilaProducto);
        }

        System.out.println("-----------------------------------------------------------------------------------------------");
        System.out.printf("%-12s", "TOTAL VEND");
        double totalMensual = 0.0;

        for (int i = 0; i < COLUMNAS_VENDEDORES; i++) {
            System.out.printf("$%-13.2f", totalesVendedores[i]);
            totalMensual += totalesVendedores[i];
        }

        System.out.printf("| $%.2f\n", totalMensual);
        System.out.println("===============================================================================================");
    }
}
