import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class PedidoService {

  private ArrayList<Pedido> pedidos;
  private ProductoService productoService;
  private Scanner scanner;

  public PedidoService(ProductoService productoService) {
    this.pedidos = new ArrayList<>();
    this.productoService = productoService;
    this.scanner = new Scanner(System.in);
  }

  public void crearPedido() {
    if (productoService.getProductos().isEmpty()) {
      System.out.println("No hay productos disponibles para crear un pedido.");
      return;
    }

    Pedido pedido = new Pedido();
    String continuar = "S";

    do {
      productoService.mostrarProductos();

      System.out.print("Ingrese el ID del producto que desea agregar: ");
      int idProducto = scanner.nextInt();
      scanner.nextLine();

      Producto producto = productoService.getProducto(idProducto);
      if (producto == null) {
        System.out.println("Producto no encontrado. Intente nuevamente.");
        continue;
      }

      System.out.print("Ingrese la cantidad: ");
      int cantidad = scanner.nextInt();
      scanner.nextLine();

      if (cantidad > producto.getStock()) {
        System.out.println("Stock insuficiente. Stock disponible: " + producto.getStock());
        continue;
      }

      producto.setStock(producto.getStock() - cantidad);
      LineaPedido linea = new LineaPedido(producto, cantidad);
      pedido.agregarLinea(linea);

      System.out.print("¿Desea agregar otro producto? (S/N): ");
      continuar = scanner.nextLine().trim().toUpperCase();

    } while (continuar.equals("S"));

    pedidos.add(pedido);
    System.out.println("Pedido creado exitosamente con ID: " + pedido.getId());
  }

  public void mostrarPedidos() {
    if (pedidos.isEmpty()) {
      System.out.println("No hay pedidos registrados.");
      return;
    }

    System.out.println("========== LISTA DE PEDIDOS ==========");
    for (Pedido p : pedidos) {
      p.mostrarPedido();
    }
  }

  public ArrayList<Pedido> getPedidos() {
    return pedidos;
  }

  // === Persistencia JSON ===
  public void guardarPedidosEnJSON(String archivo) {
    Gson gson = new Gson();
    try (FileWriter writer = new FileWriter(archivo)) {
      gson.toJson(pedidos, writer);
    } catch (IOException e) {
      System.out.println("Error guardando pedidos: " + e.getMessage());
    }
  }

  public void cargarPedidosDesdeJSON(String archivo) {
    Gson gson = new Gson();
    try (FileReader reader = new FileReader(archivo)) {
      pedidos = gson.fromJson(reader, new TypeToken<ArrayList<Pedido>>() {
      }.getType());
      if (pedidos == null) {
        pedidos = new ArrayList<>();
      }
    } catch (IOException e) {
      System.out.println("No se pudo cargar pedidos, se creara uno nuevo.");
      pedidos = new ArrayList<>();
    }
  }
}
