package EJ3;

/**
 *
 * @author eilimeic
 */
public class Factura {
    private int numFactura;
    private int numArticulo;
    private String descripcion;
    private int cantidad;
    private double precio;
    public Factura (int numFactura, int numArticulo, String descripcion, int cantidad, double precio)
    {
        this.numFactura=numFactura;
        this.numArticulo=numArticulo;
        this.descripcion=descripcion;
        if (cantidad>0)
        this.cantidad=cantidad;
        else
        this.cantidad=0;
        if (precio>0)
        this.precio=precio;
        else
        this.precio=0.0;
    }
    
    public double obtenerMontoFactura()
    {
        return this.cantidad*this.precio;
    }
    
    public int getNumFactura() {
        return numFactura;
    }

    public void setNumFactura(int numFactura) {
        this.numFactura = numFactura;
    }

    public int getNumArticulo() {
        return numArticulo;
    }

    public void setNumArticulo(int numArticulo) {
        this.numArticulo = numArticulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        if (cantidad>0)
        this.cantidad=cantidad;
        else
        this.cantidad=0;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio>0)
        this.precio=precio;
        else
        this.precio=0.0;
    }
    
}
