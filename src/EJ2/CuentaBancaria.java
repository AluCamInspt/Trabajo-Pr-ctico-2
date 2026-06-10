package EJ2;

/**
 *
 * @author eilimeic
 */
public class CuentaBancaria {
    
    
    private double saldo;
    private double interes;

    public CuentaBancaria(double saldo, double interes) {
        this.saldo = saldo;
        this.interes = interes;
    }
    public void setInteres(double interes)
    {
        this.interes=interes;
    }
    public void ingresarDinero(double dineroIngresado)
    {
     this.saldo=this.saldo+dineroIngresado;
    }
    public void retirarDinero(double dineroAtomar)
    {
        double estado=this.saldo-dineroAtomar;
        if (estado<0)
        {
            System.out.println("El monto a retirar excede el saldo de la cuenta");
        }
        else
        {
            this.saldo=estado;
        }
    }
    public void saldoActual()
    {
        System.out.println("Saldo actual de la cuenta: "+this.saldo);
    }
    public void abonarIntereses()
    {
        this.saldo=this.saldo+this.saldo*this.interes;
    }
}
