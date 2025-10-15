package Model;

import java.util.LinkedList;
import java.util.List;

public abstract class Cliente {
    private String nombre;
    private String cedula;
    private String direccion;
    private List<Factura> listaFacturas;
    private List<Empresa> ownedByEmpresa;

    public Cliente(String nombre, String cedula, String direccion) {
        if (nombre.isBlank() || cedula.isBlank() || direccion.isBlank()) {
            throw new IllegalArgumentException("Los datos son inválidos");
        }
        this.nombre = nombre;
        this.cedula = cedula;
        this.direccion = direccion;
        this.listaFacturas = new LinkedList<>();
        this.ownedByEmpresa = new LinkedList<>();
    }

    // Getters y setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public List<Factura> getListaFacturas() { return listaFacturas; }
    public void setListaFacturas(List<Factura> listaFacturas) { this.listaFacturas = listaFacturas; }

    public List<Empresa> getOwnedByEmpresa() { return ownedByEmpresa; }
    public void setOwnedByEmpresa(List<Empresa> ownedByEmpresa) { this.ownedByEmpresa = ownedByEmpresa; }
}
