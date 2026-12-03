
public class Tienda {

    // Ubicación por defecto de la tienda (debe existir como vértice en el mapa inicial)
    public static final String UBICACION_POR_DEFECTO = "Tienda";

    // Atributos
    private ArbolProductos inventario;
    private ColaClientes colaClientes;
    private final Grafo grafo; // Mapa de ubicaciones y distancias para las entregas
    private final String ubicacion; // Punto de partida de todas las entregas

    // Constructor: la tienda se ubica en la ubicación por defecto
    public Tienda() {
        this(UBICACION_POR_DEFECTO);
    }

    // Constructor que permite indicar la ubicación de la tienda
    public Tienda(String ubicacion) {
        if (ubicacion == null || ubicacion.trim().isEmpty()) {
            throw new IllegalArgumentException("La ubicacion de la tienda no puede estar vacia.");
        }
        inventario = new ArbolProductos();
        colaClientes = new ColaClientes();
        grafo = new Grafo();
        this.ubicacion = ubicacion.trim();

        // La ubicación de la tienda se agrega al grafo desde el inicio, porque todas las rutas parten de ella
        grafo.agregarVertice(this.ubicacion);
    }

    // Getters
    public ArbolProductos getInventario() {
        return inventario;
    }

    public ColaClientes getColaClientes() {
        return colaClientes;
    }

    public Grafo getGrafo() {
        return grafo;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    // Operaciones del inventario
    public boolean registrarProducto(Producto producto) {
        return inventario.insertar(producto);
    }

    public Producto buscarProducto(String nombre) {
        return inventario.buscar(nombre);
    }

    public void mostrarInventario() {
        inventario.mostrar();
    }

    // Agrega al carrito solamente productos disponibles en el inventario.
    public boolean agregarProductoAlCarrito(Cliente cliente, String nombre, int cantidad) {
        if (cliente == null || nombre == null || nombre.trim().isEmpty()) {
            System.out.println("Debe indicar un cliente y un producto validos.");
            return false;
        }

        Producto producto = buscarProducto(nombre);
        if (producto == null) {
            System.out.println("El producto no existe en el inventario.");
            return false;
        }

        if (!producto.descontarStock(cantidad)) {
            System.out.println("Cantidad no valida o inventario insuficiente. Disponible: "
                    + producto.getCantidad());
            return false;
        }

        cliente.getCarrito().agregarAlCarrito(
                producto.getNombre(), producto.getPrecio(), producto.getCategoria(),
                producto.getFechaVencimiento(), cantidad);

        System.out.println("Producto agregado al carrito correctamente.");
        return true;
    }

    // Inserta al cliente en la cola de prioridad cuando tiene una compra.
    // Si su ubicación todavía no existe en el grafo, se agrega automáticamente como un vértice nuevo.
    public boolean registrarCliente(Cliente cliente) {
        if (cliente == null || cliente.getCarrito().estaVacia()) {
            return false;
        }

        // Inserción automática de la ubicación del cliente en el grafo
        if (!grafo.existeVertice(cliente.getUbicacion())) {
            grafo.agregarVertice(cliente.getUbicacion());
            System.out.println("La ubicacion '" + cliente.getUbicacion() + "' no existia en el mapa y fue agregada.");
            System.out.println("Recuerde conectarla con una arista para que el pedido se pueda entregar.");
        }

        colaClientes.encolar(cliente);
        return true;
    }

    public void mostrarClientesEnEspera() {
        colaClientes.mostrar();
    }

    // Atiende al cliente de mayor prioridad: calcula su ruta de entrega con Dijkstra
    // e imprime la factura junto con la ruta óptima y la distancia total.
    // Si no existe una ruta hacia el cliente, este NO se retira de la cola.
    public void atenderSiguienteCliente() {
        // Se consulta el siguiente cliente sin retirarlo todavía de la cola
        Cliente cliente = colaClientes.verFrente();
        if (cliente == null) {
            System.out.println("No hay clientes pendientes de atencion.\n");
            return;
        }

        // Se calcula el camino más corto desde la tienda hasta la ubicación del cliente
        ResultadoRuta ruta = calcularRutaEntrega(cliente);

        // Validación: si no hay ruta, el pedido no se puede entregar y el cliente se mantiene en la cola
        if (ruta == null || !ruta.existeRuta()) {
            System.out.println("\nNo se puede atender a " + cliente.getNombre() + ": no existe una ruta entre la tienda ("
                    + ubicacion + ") y su ubicacion (" + cliente.getUbicacion() + ").");
            System.out.println("El cliente permanece en la cola. Agregue una arista que conecte su ubicacion con el mapa.\n");
            return;
        }

        // Existe una ruta: ahora sí se retira al cliente de la cola y se procesa su pedido
        colaClientes.desencolar();

        System.out.println("\n--- ATENCION DEL SIGUIENTE CLIENTE ---");
        System.out.println(cliente);
        cliente.getCarrito().generarFactura();
        mostrarRutaEntrega(ruta);
    }

    // Calcula la ruta de entrega de un cliente usando el algoritmo de Dijkstra
    private ResultadoRuta calcularRutaEntrega(Cliente cliente) {
        Dijkstra dijkstra = new Dijkstra();
        return dijkstra.calcularRuta(grafo, ubicacion, cliente.getUbicacion());
    }

    // Imprime la ruta óptima y la distancia total de la entrega
    private void mostrarRutaEntrega(ResultadoRuta ruta) {
        System.out.println("==================================================");
        System.out.println("               RUTA DE ENTREGA                    ");
        System.out.println("==================================================");
        System.out.println("Ruta optima: " + String.join(" -> ", ruta.getCamino()));
        System.out.println("Distancia total: " + ruta.getDistancia() + " km");
        System.out.println("==================================================\n");
    }
}
