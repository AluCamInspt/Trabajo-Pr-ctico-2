package EJ4;

/**
 *
 * @author eilimeic
 */
public class Rectangulo {

    private double longitud = 1.0;
    private double ancho = 1.0;

    public double getLongitud() {
        return longitud;
    }

    public void setLongitud(double longitud) {

        if (longitud > 0 && longitud < 20.0) {
            this.longitud = longitud;
        } else {
            this.longitud = 1.0;
        }

    }

    public double getAncho() {
        return ancho;
    }

    public void setAncho(double ancho) {
        if (ancho > 0 && ancho < 20.0) {
            this.ancho = ancho;
        } else {
            this.ancho = 1.0;
        }
    }

    public double calcularPerimetro() {
        return (this.ancho + this.longitud) * 2;
    }

    public double calcularArea() {
        return this.ancho * this.longitud;
    }

}
