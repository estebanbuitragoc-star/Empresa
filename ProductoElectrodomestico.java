package Model;

public class ProductoElectrodomestico extends Producto {
    private int garantia; // en meses

    public ProductoElectrodomestico(String codigo, String nombre, double precio, int garantia) {
        super(codigo, nombre, precio);
        this.garantia = garantia;
    }

    public int getGarantia() { return garantia; }
    public void setGarantia(int garantia) { this.garantia = garantia; }
}
