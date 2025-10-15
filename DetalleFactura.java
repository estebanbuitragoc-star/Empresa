package Model;

public class DetalleFactura {
    private int cantidad;
    private double subTotal;
    private Producto producto;

    public DetalleFactura(int cantidad, Producto producto) {
        if (producto == null || cantidad <= 0) {
            throw new IllegalArgumentException("Los valores no son correctos");
        }
        this.cantidad = cantidad;
        this.producto = producto;
        this.subTotal = calcularSubtotal();
    }

    private double calcularSubtotal() {
        return cantidad * producto.getPrecio();
    }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public double getSubTotal() { return subTotal; }
    public void setSubTotal(double subTotal) { this.subTotal = subTotal; }

    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }

    @Override
    public String toString() {
        return "DetalleFactura{" +
                "producto=" + producto.getNombre() +
                ", cantidad=" + cantidad +
                ", subTotal=" + subTotal +
                '}';
    }
}

