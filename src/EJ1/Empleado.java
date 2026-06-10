/*
Escriba una aplicación de prueba llamada PruebaEmpleado, que demuestre 
las capacidades de la clase Empleado. 

Cree dos objetos Empleado y muestre el salario anual de cada objeto. 

Después, proporcione a cada Empleado un aumento del 10% y muestre el 
salario anual de cada Empleado otra vez.*/
package EJ1;

/**
 *
 * @author eilimeic
 */
public class Empleado {

    private String nombre;
    private String apellido;
    private double salario_mensual;

    public Empleado(String nombre, String apellido, double salario_mensual) {
        this.nombre = nombre;
        this.apellido = apellido;
        if (salario_mensual > 0) {
            this.salario_mensual = salario_mensual;
        } else {
            this.salario_mensual = 0;
        }

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre=nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public double getSalario_mensual()
    {
        return salario_mensual;
    }
    public void setSalario_mensual(double salario_mensual)
    {
        if(salario_mensual>0)
        this.salario_mensual=salario_mensual;
        else
        this.salario_mensual=0;
    }
    public double getSalarioanual()
    {
        return this.salario_mensual*12;
    }
    
}
