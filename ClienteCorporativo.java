package Model;

public class ClienteCorporativo extends Cliente {
    private String nit;
    private double descuento;

    public ClienteCorporativo(String nombre, String cedula, String direccion, String nit, double descuento) {
        super(nombre, cedula, direccion);
        if (nit.isBlank() || descuento <= 0) {
            throw new IllegalArgumentException("Los datos ingresados no son válidos");
        }
        this.nit = nit;
        this.descuento = descuento;
    }

    public String getNit() { return nit; }
    public void setNit(String nit) { this.nit = nit; }

    public double getDescuento() { return descuento; }
    public void setDescuento(double descuento) { this.descuento = descuento; }

    @Override
    public String toString() {
        return "ClienteCorporativo{" +
                "nombre='" + getNombre() + '\'' +
                ", nit='" + nit + '\'' +
                ", descuento=" + descuento + "%" +
                '}';
    }
}

