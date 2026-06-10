package EJ2;

/**
 *
 * @author eilimeic
 */

/*Realizar una aplicación sencilla para simular una cuenta bancaria (caja de ahorro). 

Una cuenta bancaria vista como un objeto tiene, por una parte, atributos que definen su estado, 
como Tipo de interés y Saldo, y por otra, operaciones que definen su comportamiento, como Establecer 
tipo de interés, Ingresar dinero, Retirar dinero, Saldo actual o Abonar intereses. 

Asegúrese que el monto a retirar no exceda el saldo de Cuenta. 

Si lo hace, el saldo debe permanecer sin cambio y el método debe 
imprimir un mensaje que indique " El monto a retirar excede el saldo de la cuenta.” 

Realice la clase PruebaCuenta para probar los diferentes métodos.*/
public class PruebaCuenta {

    public static void main(String[] args) {

        CuentaBancaria cuenta = new CuentaBancaria(10000, 0.05);
        cuenta.saldoActual();
        cuenta.ingresarDinero(1000);
        cuenta.saldoActual();
        cuenta.retirarDinero(40000);
        cuenta.retirarDinero(400);
        cuenta.saldoActual();
        cuenta.abonarIntereses();
        cuenta.saldoActual();
        cuenta.setInteres(0.10);
        cuenta.abonarIntereses();
        cuenta.saldoActual();

    }

}
