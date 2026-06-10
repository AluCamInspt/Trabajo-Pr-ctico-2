/*
Cree una clase llamada Factura, que una ferretería podría utilizar para representar 
una factura para un artículo vendido en la tienda. 

Una Factura debe incluir un número de factura, un número de articulo, la descripción del articulo, 
la cantidad de artículos de ese tipo que se van a comprar y el precio por artículo. 

Su clase debe tener un constructor que inicialice las variables de instancia. 

Proporcione los métodos get y set para cada variable de instancia. 

Además, proporcione un método llamado obtenerMontoFactura, que calcule el monto de la 
factura (es decir, que multiplique la cantidad por el precio por artículo) y después lo
devuelva como un valor double. 

Si la cantidad no es positiva, debe establecerse en 0. 

Si el precio por artículo no es positivo, debe establecerse en 0.0. 

Escriba una aplicación de prueba llamada PruebaFactura, que demuestre las capacidades de la clase Factura.
 */
package EJ3;

/**
 *
 * @author eilimeic
 */
public class PruebaFactura {

    public static void main(String[] args) {
        //factura normal
        Factura factura1 = new Factura(1001,25,"Martillo",3,1500.50);
        System.out.println("Número de factura: " + factura1.getNumFactura());
        System.out.println("Número de artículo: " + factura1.getNumArticulo());
        System.out.println("Descripción: " + factura1.getDescripcion());
        System.out.println("Cantidad: " + factura1.getCantidad());
        System.out.println("Precio: $" + factura1.getPrecio());
        System.out.println("Monto total: $" + factura1.obtenerMontoFactura());
        //factura con valores negativos
        System.out.println("--------------------------------------");
        Factura factura2 = new Factura (1002,30,"Destornillador",-5,-100);
        System.out.println("Número de factura: " + factura2.getNumFactura());
        System.out.println("Número de artículo: " + factura2.getNumArticulo());
        System.out.println("Descripción: " + factura2.getDescripcion());
        System.out.println("Cantidad: " + factura2.getCantidad());
        System.out.println("Precio: $" + factura2.getPrecio());
        System.out.println("Monto total: $" + factura2.obtenerMontoFactura());
    }

}
