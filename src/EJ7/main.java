package EJ7;

import java.util.Scanner;

/**
 *
 * @author Camila
 */
public class main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RegistroVentas registro = new RegistroVentas();
        
        System.out.println("=== SISTEMA DE NOTAS DE VENTA MENSUAL ===");
        System.out.println("Ingrese los datos solicitados. Para terminar y ver la tabla, ingrese 0 en el vendedor.");
        
        while (true) {
            System.out.print("\nNumero de vendedor (1-4) o 0 para finalizar: ");
            int vendedor = scanner.nextInt();
            if (vendedor == 0) {
                break;
            }
            
            System.out.print("Numero de producto (1-5): ");
            int producto = scanner.nextInt();
            
            System.out.print("Valor total vendido hoy de este producto: $");
            double valor = scanner.nextDouble();
            
            registro.registrarNota(vendedor, producto, valor);
        }
        
        registro.mostrarTablaResumen();
        scanner.close();
    }
}

