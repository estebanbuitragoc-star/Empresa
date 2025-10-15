package Model;

import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;

public class Factura {
    private int numero;
    private LocalDate fecha;
    private double total;
    private Cliente cliente;
    private Empresa ownedByEmpresa;
    private List<DetalleFactura> listaDetalleFactura;

    public Factura(int numero, LocalDate fecha, Cliente cliente) {
        if (numero <= 0 || cliente == null || fecha == null) {
            throw new IllegalArgumentException("Los datos ingresados no son válidos");
        }
        this.numero = numero;
        this.fecha = fecha;
        this.total = 0;
        this.cliente = cliente;
        this.listaDetalleFactura = new LinkedList<>();
    }

    public void agregarDetalleFactura(int cantidad, Producto producto) {
        if (producto == null || cantidad <= 0) {
            throw new IllegalArgumentException("Datos inválidos en detalle");
        }
        DetalleFactura detalleFactura = new DetalleFactura(cantidad, producto);
        listaDetalleFactura.add(detalleFactura);
        this.total = calcularTotal();
    }

    public double calcularTotal() {
        double subTotal = 0;
        for (DetalleFactura detalleFactura : listaDetalleFactura) {
            subTotal += detalleFactura.getSubTotal();
        }

        double descuento = 0;
        if (cliente instanceof ClienteCorporativo clienteCorporativo) {
            descuento = clienteCorporativo.getDescuento();
        } else if (cliente instanceof ClienteFrecuente clienteFrecuente) {
            descuento = 5;
        }

        this.total = subTotal - (subTotal * (descuento / 100));
        return this.total;
    }

    // Getters
    public int getNumero() { return numero; }
    public LocalDate getFecha() { return fecha; }
    public double getTotal() { return total; }
    public Cliente getCliente() { return cliente; }
    public List<DetalleFactura> getListaDetalleFactura() { return listaDetalleFactura; }

    @Override
    public String toString() {
        return "Factura{" +
                "numero=" + numero +
                ", fecha=" + fecha +
                ", cliente=" + cliente.getNombre() +
                ", total=" + total +
                '}';
    }
}
