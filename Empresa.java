package Model;

import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;

public class Empresa {
    private String nombre;
    private List<Cliente> listaClientes;
    private List<Producto> listaProductos;
    private List<Factura> listaFacturas;

    public Empresa(String nombre) {
        this.nombre = nombre;
        this.listaClientes = new LinkedList<>();
        this.listaProductos = new LinkedList<>();
        this.listaFacturas = new LinkedList<>();
    }

    // Métodos CRUD básicos
    public void registrarCliente(Cliente cliente) { listaClientes.add(cliente); }
    public void registrarProducto(Producto producto) { listaProductos.add(producto); }
    public void registrarFactura(Factura factura) { listaFacturas.add(factura); }

    public Cliente buscarCliente(String cedula) {
        return listaClientes.stream()
                .filter(c -> c.getCedula().equalsIgnoreCase(cedula))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No se encontró cliente"));
    }

    public Producto buscarProducto(String codigo) {
        return listaProductos.stream()
                .filter(p -> p.getCodigo().equalsIgnoreCase(codigo))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No se encontró producto"));
    }

    public Factura buscarFactura(int numero) {
        return listaFacturas.stream()
                .filter(f -> f.getNumero() == numero)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No se encontró factura"));
    }

    @Override
    public String toString() {
        return "Empresa{" +
                "nombre='" + nombre + '\'' +
                ", clientes=" + listaClientes.size() +
                ", productos=" + listaProductos.size() +
                ", facturas=" + listaFacturas.size() +
                '}';
    }
}
