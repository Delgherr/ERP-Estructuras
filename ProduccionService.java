// Archivo: ProduccionService.java
public class ProduccionService {
    private InventarioService inventario;

    public ProduccionService(InventarioService inventario) {
        this.inventario = inventario;
    }

    public void producir(String producto, int cantidad) {
        inventario.agregarProducto(producto, cantidad);
        System.out.println("[Producción] Producidos " + cantidad + " de " + producto);
    }
}
