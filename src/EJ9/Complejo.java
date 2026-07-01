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
public class Complejo {

    private float real;
    private float imaginaria;

    public Complejo(float parteReal, float parteImaginaria) {
        this.real = parteReal;
        this.imaginaria = parteImaginaria;
    }

    public Complejo() {
        real = 0.0f;
        imaginaria = 0.0f;
    }

    public Complejo sumar(Complejo c) {
        return new Complejo(
                this.real + c.real,
                this.imaginaria + c.imaginaria
        );
    }

    public Complejo restar(Complejo c) {
        return new Complejo(
                this.real - c.real,
                this.imaginaria - c.imaginaria
        );
    }

    // Imprimir
    public void imprimir() {
        System.out.println("(" + real + ", " + imaginaria + ")");
    }
}
