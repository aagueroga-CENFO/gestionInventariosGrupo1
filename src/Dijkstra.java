import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Dijkstra {

    // Calcula el camino más corto entre origen y destino dentro del grafo
    public ResultadoRuta calcularRuta(Grafo grafo, String origen, String destino) {
        if (grafo == null || origen == null || destino == null) {
            return ResultadoRuta.sinRuta();
        }

        String origenLimpio = origen.trim();
        String destinoLimpio = destino.trim();

        if (origenLimpio.isEmpty() || destinoLimpio.isEmpty()) {
            return ResultadoRuta.sinRuta();
        }

        Vertice verticeOrigen = grafo.buscarVertice(origenLimpio);
        Vertice verticeDestino = grafo.buscarVertice(destinoLimpio);

        if (verticeOrigen == null || verticeDestino == null) {
            return ResultadoRuta.sinRuta();
        }

        String nombreOrigen = verticeOrigen.getNombre();
        String nombreDestino = verticeDestino.getNombre();

        // Si el origen y el destino son la misma ubicación, la distancia es 0
        if (nombreOrigen.equalsIgnoreCase(nombreDestino)) {
            List<String> caminoDirecto = new ArrayList<>();
            caminoDirecto.add(nombreOrigen);
            return new ResultadoRuta(caminoDirecto, 0.0);
        }

        Map<String, Double> distancias = new HashMap<>();
        Map<String, String> anteriores = new HashMap<>();
        Set<String> visitados = new HashSet<>();

        List<Vertice> todosLosVertices = grafo.getVertices();
        for (Vertice v : todosLosVertices) {
            distancias.put(v.getNombre(), Double.POSITIVE_INFINITY);
            anteriores.put(v.getNombre(), null);
        }
        distancias.put(nombreOrigen, 0.0);

        while (visitados.size() < todosLosVertices.size()) {
            String actual = obtenerSiguienteNoVisitadoMenorDistancia(distancias, visitados);

            // Si no queda ningún vértice alcanzable con distancia finita, detenemos
            if (actual == null || Double.isInfinite(distancias.get(actual))) {
                break;
            }

            if (actual.equals(nombreDestino)) {
                break;
            }

            visitados.add(actual);

            double distanciaActual = distancias.get(actual);
            List<Arista> adyacentes = grafo.getAdyacentes(actual);

            for (Arista arista : adyacentes) {
                if (arista == null || arista.getDestino() == null) {
                    continue;
                }

                String vecino = arista.getDestino().getNombre();
                if (visitados.contains(vecino)) {
                    continue;
                }

                double pesoArista = arista.getDistancia();
                if (!Double.isFinite(pesoArista) || pesoArista < 0) {
                    continue;
                }

                double nuevaDistancia = distanciaActual + pesoArista;
                if (nuevaDistancia < distancias.get(vecino)) {
                    distancias.put(vecino, nuevaDistancia);
                    anteriores.put(vecino, actual);
                }
            }
        }

        double distanciaFinal = distancias.get(nombreDestino);
        if (Double.isInfinite(distanciaFinal)) {
            return ResultadoRuta.sinRuta();
        }

        List<String> camino = reconstruirCamino(anteriores, nombreOrigen, nombreDestino);
        if (camino.isEmpty()) {
            return ResultadoRuta.sinRuta();
        }

        return new ResultadoRuta(camino, distanciaFinal);
    }

    // Busca el vértice no visitado con menor distancia acumulada
    private String obtenerSiguienteNoVisitadoMenorDistancia(Map<String, Double> distancias, Set<String> visitados) {
        String mejorVertice = null;
        double menorDistancia = Double.POSITIVE_INFINITY;

        for (Map.Entry<String, Double> entry : distancias.entrySet()) {
            String vertice = entry.getKey();
            if (visitados.contains(vertice)) {
                continue;
            }
            double dist = entry.getValue();
            if (dist < menorDistancia) {
                menorDistancia = dist;
                mejorVertice = vertice;
            }
        }

        return mejorVertice;
    }

    // Reconstruye la ruta desde el origen hasta el destino usando el mapa de predecesores
    private List<String> reconstruirCamino(Map<String, String> anteriores, String origen, String destino) {
        List<String> camino = new ArrayList<>();
        String actual = destino;

        while (actual != null) {
            camino.add(actual);
            if (actual.equals(origen)) {
                Collections.reverse(camino);
                return camino;
            }
            actual = anteriores.get(actual);
        }

        return Collections.emptyList();
    }
}