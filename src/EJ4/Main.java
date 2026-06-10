/*
 Ejercicio 4

Cree una clase llamada Rectángulo con los atributos longitud y anchura, cada uno 
con un valor predeterminado de 1. 

Debe tener métodos para calcular el perímetro y el área del rectángulo. 

Debe tener métodos get y set para longitud y anchura. 

Los métodos set deben verificar que longitud y anchura sean números de punto flotante mayores de 0.0, 
y menores de 20.0. 

Escriba un programa para probar la clase Rectángulo y cada uno de sus métodos.*/
package EJ4;

/**
 *
 * @author eilimeic
 */
public class Main {

    public static void main(String[] args) {
        Rectangulo r = new Rectangulo();

        System.out.println("Valores iniciales:");
        System.out.println("Longitud: " + r.getLongitud());
        System.out.println("Ancho: " + r.getAncho());
        System.out.println("Área: " + r.calcularArea());
        System.out.println("Perímetro: " + r.calcularPerimetro());

        r.setLongitud(10.5);
        r.setAncho(5.2);

        System.out.println("\nDespués de modificar:");
        System.out.println("Longitud: " + r.getLongitud());
        System.out.println("Ancho: " + r.getAncho());
        System.out.println("Área: " + r.calcularArea());
        System.out.println("Perímetro: " + r.calcularPerimetro());

        // Prueba de validación
        r.setLongitud(25.0);
        r.setAncho(-3.0);

        System.out.println("\nDespués de intentar valores inválidos:");
        System.out.println("Longitud: " + r.getLongitud());
        System.out.println("Ancho: " + r.getAncho());
    }
}
