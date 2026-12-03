public class MapaInicial {
    // Crea un mapa independiente para realizar pruebas.
    public static Grafo crearMapa() {
        Grafo grafo = new Grafo();
        cargarMapa(grafo);
        return grafo;
    }

    // Permite cargar las ubicaciones en el grafo que ya pertenece a Tienda.
    // Las distancias son ficticias y se expresan en kilometros.
    public static void cargarMapa(Grafo grafo) {
        if (grafo == null) {
            throw new IllegalArgumentException("El grafo no puede ser nulo.");
        }
        grafo.agregarVertice("Tienda");
        grafo.agregarVertice("San Jose");
        grafo.agregarVertice("Heredia");
        grafo.agregarVertice("Alajuela");
        grafo.agregarVertice("Cartago");
        grafo.agregarVertice("Escazu");

        grafo.agregarArista("Tienda", "San Jose", 4);
        grafo.agregarArista("Tienda", "Escazu", 6);
        grafo.agregarArista("San Jose", "Heredia", 12);
        grafo.agregarArista("San Jose", "Cartago", 22);
        grafo.agregarArista("Heredia", "Alajuela", 11);
        grafo.agregarArista("Escazu", "Alajuela", 18);
        grafo.agregarArista("San Jose", "Escazu", 8);
        grafo.agregarArista("Heredia", "Cartago", 30);
    }

    // Prueba independiente: no modifica Main ni ejecuta Dijkstra.
    public static void main(String[] args) {
        Grafo grafo = crearMapa();
        grafo.mostrarGrafo();
    }
}
