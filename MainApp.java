import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        InventarioService inventario = new InventarioService();
        VentasService ventas = new VentasService(inventario);
        ProduccionService produccion = new ProduccionService(inventario);
        ComprasService compras = new ComprasService(inventario);
        FinanzasService finanzas = new FinanzasService();
        ChecadorService checador = new ChecadorService();

        ApiGateway gateway = new ApiGateway(ventas, produccion, inventario, compras, finanzas, checador);

        boolean salir = false;

        System.out.println("=== ERP Estructuras - Simulación de Microservicios ===");

        while (!salir) {
            System.out.println("\n--- Menú Principal ---");
            System.out.println("1. Agregar producto al inventario");
            System.out.println("2. Crear pedido de ventas");
            System.out.println("3. Producir producto");
            System.out.println("4. Comprar producto a proveedor");
            System.out.println("5. Registrar transacción financiera");
            System.out.println("6. Registrar checada de empleado");
            System.out.println("7. Salir");
            System.out.print("Selecciona una opción: ");

            int opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Nombre del producto: ");
                    String prod = sc.nextLine();
                    System.out.print("Cantidad: ");
                    int cant = sc.nextInt();
                    gateway.agregarProducto(prod, cant);
                    break;

                case 2:
                    System.out.print("Cliente: ");
                    String cliente = sc.nextLine();
                    System.out.print("Producto: ");
                    String pVenta = sc.nextLine();
                    System.out.print("Cantidad: ");
                    int cVenta = sc.nextInt();
                    gateway.crearPedido(cliente, pVenta, cVenta);
                    break;

                case 3:
                    System.out.print("Producto: ");
                    String pProd = sc.nextLine();
                    System.out.print("Cantidad producida: ");
                    int cProd = sc.nextInt();
                    gateway.producir(pProd, cProd);
                    break;

                case 4:
                    System.out.print("Producto: ");
                    String pComp = sc.nextLine();
                    System.out.print("Cantidad comprada: ");
                    int cComp = sc.nextInt();
                    gateway.comprar(pComp, cComp);
                    break;

                case 5:
                    System.out.print("Detalle de la transacción: ");
                    String detalle = sc.nextLine();
                    System.out.print("Monto: ");
                    double monto = sc.nextDouble();
                    gateway.registrarTransaccion(detalle, monto);
                    break;

                case 6:
                    System.out.print("Empleado: ");
                    String emp = sc.nextLine();
                    System.out.print("Hora (HH:mm): ");
                    String hora = sc.nextLine();
                    gateway.registrarChecada(emp, hora);
                    break;

                case 7:
                    salir = true;
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        }

        sc.close();
    }
}
