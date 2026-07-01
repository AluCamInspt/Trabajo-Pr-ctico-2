/*
Ejercicio 9

Cree una clase llamada Complejo para realizar operaciones aritméticas con números complejos. 

Estos números tienen la forma

parte Real + parte imaginaria * i

Escriba un programa para probar su clase. Use variables de punto flotante para 
representar los datos private de la clase.

Proporcione un constructor que permita que un objeto de esta clase se inicialice 
al declararse. 

Proporcione un constructor sin argumentos con valores predeterminados, en caso de 
que no se proporcionen inicializadores. 

Ofrezca métodos public que realicen las siguientes operaciones:

a) Sumar dos números Complejos: las partes reales se suman entre sí y las partes 
imaginarias también.

b) Restar dos números Complejos: la parte real del operando derecho se resta de 
la parte real del operando izquierdo, y la parte imaginaria del operando derecho se 
resta de la parte imaginaria del operando izquierdo.

c) Imprimir números Complejos en la forma (parte Real, parte imaginaria) .


*/
package EJ9;

/**
 *
 * @author eilimeic
 */
public class main {

    public static void main(String[] args) {
  Complejo c1 = new Complejo(4, 3);
        Complejo c2 = new Complejo(2, 1);

        Complejo suma = c1.sumar(c2);
        Complejo resta = c1.restar(c2);

        System.out.print("Complejo 1: ");
        c1.imprimir();

        System.out.print("Complejo 2: ");
        c2.imprimir();

        System.out.print("Suma: ");
        suma.imprimir();

        System.out.print("Resta: ");
        resta.imprimir();    }
    
}
