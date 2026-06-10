
package EJ1;

/**
 *
 * @author eilimeic
 */
/*Cree una clase llamada Empleado, que incluya tres variables de instancia: el nombre (
String), un apellido (String) y un salario mensual (double). 

Su clase debe tener un constructor que inicialice las tres variables de instancia. 

Proporcione los métodos get y set para cada variable de instancia. 

Si el salario mensual no es positivo, no establezca su valor. 

Escriba una aplicación de prueba llamada PruebaEmpleado, que demuestre 
las capacidades de la clase Empleado. 

Cree dos objetos Empleado y muestre el salario anual de cada objeto. 

Después, proporcione a cada Empleado un aumento del 10% y muestre el 
salario anual de cada Empleado otra vez.*/

public class PruebaEmpleado {

    public static void main(String[] args) 
    {
        Empleado cristian=new Empleado("Cristian","Julio",20000);
        Empleado anto=new Empleado("Antonella","Ruiz",90000);
        System.out.println("Salario anual de "+cristian.getNombre()+" $"+cristian.getSalarioanual());
        System.out.println("Salario anual de "+anto.getNombre()+" $"+anto.getSalarioanual());
        cristian.setSalario_mensual(cristian.getSalario_mensual()*0.1+cristian.getSalario_mensual());
        anto.setSalario_mensual(anto.getSalario_mensual()*0.1+anto.getSalario_mensual());
        System.out.println("Salario anual de "+cristian.getNombre()+" $"+cristian.getSalarioanual());
        System.out.println("Salario anual de "+anto.getNombre()+" $"+anto.getSalarioanual());

    }
    
}
