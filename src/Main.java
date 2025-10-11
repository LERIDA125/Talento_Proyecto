import java.util.Scanner;

public class Main {

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    ProductoService productoService = new ProductoService();
    PedidoService pedidoService = new PedidoService(productoService);

    // === Cargar persistencia al iniciar ===
    productoService.cargarProductosDesdeJSON("productos.json");
    pedidoService.cargarPedidosDesdeJSON("pedidos.json");

    int opcion;

    do {
      System.out.println("===================================");
      System.out.println(" SISTEMA DE GESTION - TECHLAB ");
      System.out.println("===================================");
      System.out.println("1) Agregar producto");
      System.out.println("2) Listar productos");
      System.out.println("3) Buscar/Actualizar producto");
      System.out.println("4) Eliminar producto");
      System.out.println("5) Crear un pedido");
      System.out.println("6) Listar pedidos");
      System.out.println("7) Salir");
      System.out.print("Elija una opcion: ");

      opcion = scanner.nextInt();
      scanner.nextLine();

      switch (opcion) {
        case 1:
          productoService.agregarProducto();
          break;
        case 2:
          productoService.listarProductos();
          break;
        case 3:
          productoService.editarProducto();
          break;
        case 4:
          System.out.print("Ingrese el ID del producto a eliminar: ");
          int idEliminar = scanner.nextInt();
          scanner.nextLine();
          productoService.removeProductoPorId(idEliminar);
          break;
        case 5:
          pedidoService.crearPedido();
          break;
        case 6:
          pedidoService.mostrarPedidos();
          break;
        case 7:
          System.out.println("Saliendo del sistema...");
          // === Guardar persistencia al salir ===
          productoService.guardarProductosEnJSON("productos.json");
          pedidoService.guardarPedidosEnJSON("pedidos.json");
          break;
        default:
          System.out.println("Opcion invalida. Intente nuevamente.");
          break;
      }

      System.out.println();

    } while (opcion != 7);

    scanner.close();
  }
}
