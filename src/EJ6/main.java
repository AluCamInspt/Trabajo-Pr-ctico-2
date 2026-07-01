package EJ6;

import java.util.Scanner;

/**
 *
 * @author Camila
 */
public class main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        VendedorLenovo vendedor = new VendedorLenovo();

        System.out.println("=== SISTEMA DE VENTAS LENOVO ===");
        System.out.println("Ingrese el número de artículo vendido (1 al 4).");
        System.out.println("Ingrese 0 para finalizar la carga de datos.\n");

        while (true) {
            System.out.print("Número de artículo vendido: ");
            int articulo = scanner.nextInt();

            if (articulo == 0) {
                break;
            }

            vendedor.registrarVenta(articulo);
        }

        System.out.println("\n=====================================");
        System.out.println("        RESUMEN DE INGRESOS          ");
        System.out.println("=====================================");
        System.out.printf("Ventas brutas totales:    $%.2f\n", vendedor.getVentasBrutas());
        System.out.printf("Sueldo total de la semana: $%.2f\n", vendedor.calcularSueldoSemanal());
        System.out.println("=====================================");

        scanner.close();
    }
}
