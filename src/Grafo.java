import java.util.ArrayList;

public class Grafo {
    private final ArrayList<Vertice> vertices;

    public Grafo() {
        vertices = new ArrayList<>();
    }

    public boolean estaVacio() { return vertices.isEmpty(); }

    // Inserta una ubicacion si su nombre es valido y no existe.
    public boolean agregarVertice(String nombre) {
        if (nombre == null || nombre.trim().isEmpty() || existeVertice(nombre)) {
            return false;
        }
        vertices.add(new Vertice(nombre));
        return true;
    }

    // Busca una ubicacion sin distinguir mayusculas y minusculas.
    public Vertice buscarVertice(String nombre) {
        if (nombre == null) return null;
        for (Vertice vertice : vertices) {
            if (vertice.getNombre().equalsIgnoreCase(nombre.trim())) {
                return vertice;
            }
        }
        return null;
    }

    public boolean existeVertice(String nombre) {
        return buscarVertice(nombre) != null;
    }

    // Registra la conexion en ambos sentidos porque el grafo no es dirigido.
    public boolean agregarArista(String origen, String destino, double distancia) {
        Vertice verticeOrigen = buscarVertice(origen);
        Vertice verticeDestino = buscarVertice(destino);

        if (verticeOrigen == null || verticeDestino == null || verticeOrigen == verticeDestino
                || !Double.isFinite(distancia) || distancia <= 0) {
            return false;
        }
        if (existeArista(origen, destino)) return false;

        verticeOrigen.agregarArista(new Arista(verticeOrigen, verticeDestino, distancia));
        verticeDestino.agregarArista(new Arista(verticeDestino, verticeOrigen, distancia));
        return true;
    }

    public boolean existeArista(String origen, String destino) {
        Vertice verticeOrigen = buscarVertice(origen);
        Vertice verticeDestino = buscarVertice(destino);
        if (verticeOrigen == null || verticeDestino == null) return false;
        for (Arista arista : verticeOrigen.getAristas()) {
            if (arista.getDestino() == verticeDestino) return true;
        }
        return false;
    }

    // Metodos de consulta para el algoritmo de Dijkstra.
    public ArrayList<Vertice> getVertices() { return new ArrayList<>(vertices); }

    public ArrayList<Arista> getAdyacentes(String nombre) {
        Vertice vertice = buscarVertice(nombre);
        return vertice == null ? new ArrayList<>() : vertice.getAristas();
    }

    public void mostrarGrafo() {
        System.out.println("==================================================");
        System.out.println("               MAPA DE UBICACIONES                ");
        System.out.println("==================================================");
        if (estaVacio()) {
            System.out.println("El grafo esta vacio.");
        }
        for (Vertice vertice : vertices) {
            System.out.print(vertice.getNombre() + " -> ");
            ArrayList<Arista> conexiones = vertice.getAristas();
            if (conexiones.isEmpty()) {
                System.out.println("Sin conexiones");
            } else {
                for (int i = 0; i < conexiones.size(); i++) {
                    if (i > 0) System.out.print(", ");
                    System.out.print(conexiones.get(i));
                }
                System.out.println();
            }
        }
        System.out.println("==================================================\n");
    }

    public void mostrar() { mostrarGrafo(); }
}
