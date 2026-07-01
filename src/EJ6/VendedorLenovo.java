package EJ6;

public class VendedorLenovo {

    private double ventasBrutas;

    public VendedorLenovo() {
        this.ventasBrutas = 0.0;
    }

    public void registrarVenta(int articulo) {
        switch (articulo) {
            case 1:
                this.ventasBrutas += 7239.99;
                return;
            case 2:
                this.ventasBrutas += 9129.75;
                return;
            case 3:
                this.ventasBrutas += 6899.95;
                return;
            case 4:
                this.ventasBrutas += 13150.89;
                return;
            default:
                System.out.println("El articulo no existe");
                return;
        }
    }

    public double getVentasBrutas() {
        return this.ventasBrutas;
    }

    public double calcularSueldoSemanal() {
        return 2000.0 + (this.ventasBrutas * 0.06);
    }
}
