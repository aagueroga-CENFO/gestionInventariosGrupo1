public class Arista {
    private final Vertice origen;
    private final Vertice destino;
    private final double distancia;

    public Arista(Vertice origen, Vertice destino, double distancia) {
        if (origen == null || destino == null) {
            throw new IllegalArgumentException("Las ubicaciones deben existir.");
        }
        if (origen.getNombre().equalsIgnoreCase(destino.getNombre())) {
            throw new IllegalArgumentException("Las ubicaciones deben ser diferentes.");
        }
        if (!Double.isFinite(distancia) || distancia <= 0) {
            throw new IllegalArgumentException("La distancia debe ser positiva y finita.");
        }
        this.origen = origen;
        this.destino = destino;
        this.distancia = distancia;
    }

    public Vertice getOrigen() { return origen; }
    public Vertice getDestino() { return destino; }
    public double getDistancia() { return distancia; }

    @Override
    public String toString() {
        return destino.getNombre() + " (" + distancia + " km)";
    }
}
