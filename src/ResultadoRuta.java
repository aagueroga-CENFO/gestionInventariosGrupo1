import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ResultadoRuta {

    private final boolean existeRuta;
    private final double distancia;
    private final List<String> camino;

    // Constructor para cuando existe una ruta válida
    public ResultadoRuta(List<String> camino, double distancia) {
        if (camino == null || camino.isEmpty() || !Double.isFinite(distancia) || distancia < 0) {
            this.existeRuta = false;
            this.distancia = -1.0;
            this.camino = Collections.emptyList();
        } else {
            this.existeRuta = true;
            this.distancia = distancia;
            this.camino = Collections.unmodifiableList(new ArrayList<>(camino));
        }
    }

    // Constructor auxiliar para cuando no existe ruta
    public static ResultadoRuta sinRuta() {
        return new ResultadoRuta(Collections.emptyList(), -1.0);
    }

    public boolean existeRuta() {
        return existeRuta;
    }

    public double getDistancia() {
        return distancia;
    }

    public List<String> getCamino() {
        return camino;
    }
}