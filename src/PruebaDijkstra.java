public class PruebaDijkstra {

    public static void main(String[] args) {
        Dijkstra dijkstra = new Dijkstra();

        // 1. Prueba con el mapa inicial del proyecto
        Grafo mapa = MapaInicial.crearMapa();
        mapa.mostrarGrafo();

        imprimirResultado("Tienda -> Alajuela (via Heredia: 4+12+11=27 vs via Escazu: 6+18=24)",
                dijkstra.calcularRuta(mapa, "Tienda", "Alajuela"));

        imprimirResultado("Tienda -> Cartago (directo via San Jose: 4+22=26 vs via Heredia: 4+12+30=46)",
                dijkstra.calcularRuta(mapa, "Tienda", "Cartago"));

        imprimirResultado("Origen igual a destino (Tienda -> Tienda)",
                dijkstra.calcularRuta(mapa, "Tienda", "Tienda"));

        // 2. Prueba con ubicación desconectada (sin aristas)
        mapa.agregarVertice("Limon");
        imprimirResultado("Destino sin conexiones (Tienda -> Limon)",
                dijkstra.calcularRuta(mapa, "Tienda", "Limon"));

        // 3. Prueba con ubicaciones inexistentes o nulas
        imprimirResultado("Destino inexistente (Tienda -> Guanacaste)",
                dijkstra.calcularRuta(mapa, "Tienda", "Guanacaste"));

        imprimirResultado("Grafo nulo",
                dijkstra.calcularRuta(null, "Tienda", "San Jose"));
    }

    private static void imprimirResultado(String descripcion, ResultadoRuta resultado) {
        System.out.println("Prueba: " + descripcion);
        if (resultado == null || !resultado.existeRuta()) {
            System.out.println("   Resultado: NO existe ruta disponible.\n");
        } else {
            System.out.println("   Ruta: " + String.join(" -> ", resultado.getCamino()));
            System.out.println("   Distancia total: " + resultado.getDistancia() + " km\n");
        }
    }
}