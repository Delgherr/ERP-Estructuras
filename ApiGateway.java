public class ApiGateway {
    private VentasService ventas;
    private ProduccionService produccion;
    private InventarioService inventario;
    private ComprasService compras;
    private FinanzasService finanzas;
    private ChecadorService checador;

    public ApiGateway(
            VentasService ventas,
            ProduccionService produccion,
            InventarioService inventario,
            ComprasService compras,
            FinanzasService finanzas,
            ChecadorService checador
    ) {
        this.ventas = ventas;
        this.produccion = produccion;
        this.inventario = inventario;
        this.compras = compras;
        this.finanzas = finanzas;
        this.checador = checador;
    }

    // Métodos de fachada (el usuario solo llama al Gateway)

    public void agregarProducto(String nombre, int cantidad) {
        inventario.agregarProducto(nombre, cantidad);
    }

    public void crearPedido(String cliente, String producto, int cantidad) {
        ventas.crearPedido(cliente, producto, cantidad);
    }

    public void producir(String producto, int cantidad) {
        produccion.producir(producto, cantidad);
    }

    public void comprar(String producto, int cantidad) {
        compras.comprar(producto, cantidad);
    }

    public void registrarTransaccion(String detalle, double monto) {
        finanzas.registrarTransaccion(detalle, monto);
    }

    public void registrarChecada(String empleado, String hora) {
        checador.registrarChecada(empleado, hora);
    }
}
