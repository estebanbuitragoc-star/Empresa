package Model;

import java.util.List;

public abstract class Producto {
    private String codigo;
    private String nombre;
    private double precio;
    private List<DetalleFactura> listaDetalleFacturas;
    private List<Empresa> ownedByEmpresa;

    public Producto(String codigo, String nombre, double precio) {
        if (codigo.isBlank() || nombre.isBlank() || precio <= 0) {
            throw new IllegalArgumentException("Los datos del producto son inválidos");
        }
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public List<DetalleFactura> getListaDetalleFacturas() { return listaDetalleFacturas; }
    public void setListaDetalleFacturas(List<DetalleFactura> listaDetalleFacturas) { this.listaDetalleFacturas = listaDetalleFacturas; }

    public List<Empresa> getOwnedByEmpresa() { return ownedByEmpresa; }
    public void setOwnedByEmpresa(List<Empresa> ownedByEmpresa) { this.ownedByEmpresa = ownedByEmpresa; }
}
