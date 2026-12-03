import java.util.ArrayList;

public class Vertice {
    private final String nombre;
    private final ArrayList<Arista> aristas;

    public Vertice(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("La ubicacion no puede estar vacia.");
        }
        this.nombre = nombre.trim();
        this.aristas = new ArrayList<>();
    }

    public String getNombre() { return nombre; }

    // Devuelve una copia para proteger las conexiones del grafo.
    public ArrayList<Arista> getAristas() { return new ArrayList<>(aristas); }

    // Uso interno del grafo para registrar conexiones.
    void agregarArista(Arista arista) { aristas.add(arista); }

    @Override
    public String toString() { return nombre; }
}
