// Archivo: ComprasService.java
public class ComprasService {
    private InventarioService inventario;

    public ComprasService(InventarioService inventario) {
        this.inventario = inventario;
    }

    public void comprar(String producto, int cantidad) {
        inventario.agregarProducto(producto, cantidad);
        System.out.println("[Compras] Comprados " + cantidad + " de " + producto + " al proveedor.");
    }
}
