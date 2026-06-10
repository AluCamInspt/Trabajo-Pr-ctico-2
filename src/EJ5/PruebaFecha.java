/*
 Ejercicio 5

Cree una clase llamada Fecha, que incluya tres variables de instancia: un mes (int), 
un día (int) y un año (int). 

Su clase debe tener un constructor que inicialice las tres variables de instancia, y debe verificar 
que los valores que se proporcionan son correctos. 

Proporcione los métodos get y set para cada variable de instancia. 

Proporcione un método mostrarFecha , para Imprimir la fecha en varios formatos, como

     05/21/2010

     Junio 14, 2012

     20 Agosto 11

Usar constructores sobrecargados para crear objetos Fecha inicializados con 
fechas de los formatos solicitados para imprimir. 

En el primer caso, el constructor debe recibir tres valores enteros. 

En el segundo, debe recibir un objeto String y dos valores enteros. 

En el tercero debe recibir un valor entero, string y otro entero. 

Escriba una aplicación de prueba llamada PruebaFecha, que demuestre las capacidades de la clase Fecha.
 */
package EJ5;

/**
 *
 * @author eilimeic
 */
public class PruebaFecha {

    public static void main(String[] args) {
        Fecha f1 = new Fecha(5, 21, 2010);
        Fecha f2 = new Fecha("Junio", 14, 2012);
        Fecha f3 = new Fecha(20, "Agosto", 11);

        f1.mostrarFecha();
        f2.mostrarFecha();
        f3.mostrarFecha();
    }

}
