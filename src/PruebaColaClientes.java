public class PruebaColaClientes {

    // Prueba independiente de Cliente, ColaClientes y de la atención con rutas en Tienda
    public static void main(String[] args) {
        probarCola();
        probarValidaciones();
        probarAtencionConRutas();
    }

    // Prueba 1: orden de atención de la cola de prioridad
    private static void probarCola() {
        System.out.println("===== PRUEBA 1: COLA DE PRIORIDAD =====");
        ColaClientes cola = new ColaClientes();

        // Estado inicial de la cola
        System.out.println("Cola vacia al inicio: " + cola.estaVacia());
        System.out.println("Desencolar con la cola vacia: " + cola.desencolar());
        System.out.println();

        // Clientes con prioridades mezcladas y distintas ubicaciones de entrega
        cola.encolar(new Cliente("Ana", 3, "San Pedro"));
        cola.encolar(new Cliente("Luis", 1, "Curridabat"));
        cola.encolar(new Cliente("Maria", 2, "Zapote"));
        cola.encolar(new Cliente("Carlos", 1, "San Pedro"));
        cola.encolar(new Cliente("Sofia", 3, "Sabanilla"));
        cola.encolar(new Cliente("Diego", 2, "Curridabat"));

        cola.mostrar();

        // Consulta del frente sin retirarlo
        System.out.println("Proximo en ser atendido: " + cola.verFrente());
        System.out.println("Clientes en espera: " + cola.getTamanio());
        System.out.println();

        // Atención de todos los clientes en orden de prioridad
        System.out.println("Orden de atencion:");
        while (!cola.estaVacia()) {
            Cliente atendido = cola.desencolar();
            System.out.println("   Atendiendo a " + atendido);
        }
        System.out.println("Cola vacia al final: " + cola.estaVacia());
        System.out.println();
    }

    // Prueba 2: validaciones del constructor de Cliente
    private static void probarValidaciones() {
        System.out.println("===== PRUEBA 2: VALIDACIONES DE CLIENTE =====");
        probarCreacion("", 1, "San Pedro");
        probarCreacion("Pedro", 0, "San Pedro");
        probarCreacion("Pedro", 4, "San Pedro");
        probarCreacion("Pedro", 2, "");
        probarCreacion("Pedro", 2, null);
        probarCreacion("Pedro", 2, "  Zapote  ");

        // Verificación del carrito y de la ubicación
        Cliente conCarrito = new Cliente("Laura", 2, "Curridabat");
        System.out.println("   Carrito de Laura vacio: " + conCarrito.getCarrito().estaVacia());
        System.out.println("   Ubicacion de Laura: " + conCarrito.getUbicacion());
        System.out.println();
    }

    // Prueba 3: registro de clientes en la tienda y atención con cálculo de ruta
    private static void probarAtencionConRutas() {
        System.out.println("===== PRUEBA 3: ATENCION CON RUTAS DE ENTREGA =====");
        Tienda tienda = new Tienda();
        tienda.registrarProducto(new Producto("Leche", 950.0, "Lacteos", "2026-12-30", 20));

        // Mapa pequeño de prueba: Tienda - Zapote - Curridabat, y un atajo más largo Tienda - Curridabat
        Grafo grafo = tienda.getGrafo();
        grafo.agregarVertice("Zapote");
        grafo.agregarVertice("Curridabat");
        grafo.agregarArista(tienda.getUbicacion(), "Zapote", 2.5);
        grafo.agregarArista("Zapote", "Curridabat", 3.0);
        grafo.agregarArista(tienda.getUbicacion(), "Curridabat", 7.0);

        // Cliente premium en una ubicación nueva y sin conexiones: se agrega solo al grafo
        Cliente sinRuta = new Cliente("Sofia", 3, "Isla Sin Puente");
        tienda.agregarProductoAlCarrito(sinRuta, "Leche", 1);
        tienda.registrarCliente(sinRuta);
        System.out.println("La ubicacion de Sofia ahora existe en el grafo: " + grafo.existeVertice("Isla Sin Puente"));

        // Cliente básico en una ubicación que sí tiene ruta
        Cliente conRuta = new Cliente("Luis", 1, "Curridabat");
        tienda.agregarProductoAlCarrito(conRuta, "Leche", 2);
        tienda.registrarCliente(conRuta);

        // Sofía tiene mayor prioridad, pero no hay ruta: no debe salir de la cola
        System.out.println("\nIntento de atencion sin ruta disponible:");
        tienda.atenderSiguienteCliente();
        System.out.println("Clientes en espera despues del intento: " + tienda.getColaClientes().getTamanio()
                + " (se esperaba 2)");

        // Se conecta la ubicación de Sofía al mapa y ahora sí se puede atender
        grafo.agregarArista("Zapote", "Isla Sin Puente", 4.0);
        System.out.println("\nSe agrego la arista Zapote - Isla Sin Puente (4.0 km). Nuevo intento:");
        tienda.atenderSiguienteCliente();

        // Luis: la ruta corta pasa por Zapote (2.5 + 3.0 = 5.5 km) en lugar del atajo directo de 7.0 km
        tienda.atenderSiguienteCliente();
        System.out.println("Clientes en espera al final: " + tienda.getColaClientes().getTamanio());
    }

    // Intenta crear un cliente y muestra si fue aceptado o rechazado
    private static void probarCreacion(String nombre, int prioridad, String ubicacion) {
        try {
            Cliente cliente = new Cliente(nombre, prioridad, ubicacion);
            System.out.println("   Se creo el " + cliente);
        } catch (IllegalArgumentException e) {
            System.out.println("   Rechazado ('" + nombre + "', " + prioridad + ", '" + ubicacion + "'): "
                    + e.getMessage());
        }
    }
}
