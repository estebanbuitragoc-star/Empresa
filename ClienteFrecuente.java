package Model;

public class ClienteFrecuente extends Cliente {
    private int numeroPuntos;

    public ClienteFrecuente(String nombre, String cedula, String direccion, int numeroPuntos) {
        super(nombre, cedula, direccion);
        this.numeroPuntos = numeroPuntos;
    }

    public int getNumeroPuntos() { return numeroPuntos; }
    public void setNumeroPuntos(int numeroPuntos) { this.numeroPuntos = numeroPuntos; }

    @Override
    public String toString() {
        return "ClienteFrecuente{" +
                "nombre='" + getNombre() + '\'' +
                ", puntos=" + numeroPuntos +
                '}';
    }
}
