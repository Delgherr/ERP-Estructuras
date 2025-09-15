// Archivo: InventarioService.java
import java.util.HashMap;
import java.util.Map;

public class InventarioService {
    private Map<String, Integer> stock = new HashMap<>();

    public void agregarProducto(String nombre, int cantidad) {
        stock.put(nombre, stock.getOrDefault(nombre, 0) + cantidad);
        System.out.println("[Inventarios] Agregado " + cantidad + " de " + nombre + ". Total: " + stock.get(nombre));
    }

    public boolean descontarProducto(String nombre, int cantidad) {
        int actual = stock.getOrDefault(nombre, 0);
        if (actual >= cantidad) {
            stock.put(nombre, actual - cantidad);
            System.out.println("[Inventarios] Descontado " + cantidad + " de " + nombre + ". Quedan: " + stock.get(nombre));
            return true;
        } else {
            System.out.println("[Inventarios] No hay suficiente stock de " + nombre);
            return false;
        }
    }
}
