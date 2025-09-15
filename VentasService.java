// Archivo: VentasService.java
public class VentasService {
    private InventarioService inventario;

    public VentasService(InventarioService inventario) {
        this.inventario = inventario;
    }

    public void crearPedido(String cliente, String producto, int cantidad) {
        System.out.println("[Ventas] Pedido creado por " + cliente + " de " + cantidad + " de " + producto);
        if (inventario.descontarProducto(producto, cantidad)) {
            System.out.println("[Ventas] Pedido confirmado para " + cliente);
        } else {
            System.out.println("[Ventas] Pedido no pudo confirmarse, falta stock.");
        }
    }
}
