import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class ProductoService {

  private ArrayList<Producto> productos;
  private Scanner scanner;

  public ProductoService() {
    productos = new ArrayList<>();
    scanner = new Scanner(System.in);
  }

  // === Agregar producto ===
  public void agregarProducto() {
    System.out.println("Seleccione el tipo de producto:");
    System.out.println("1) Laptop");
    System.out.println("2) Smartphone");
    System.out.println("3) Generico");
    System.out.print("Opcion: ");
    int tipo = scanner.nextInt();
    scanner.nextLine();

    System.out.print("Ingrese el nombre del producto: ");
    String nombre = scanner.nextLine();

    System.out.print("Ingrese el precio del producto: ");
    double precio = scanner.nextDouble();

    System.out.print("Ingrese el stock disponible: ");
    int stock = scanner.nextInt();
    scanner.nextLine();

    Producto producto = null;

    switch (tipo) {
      case 1:
        System.out.print("Procesador: ");
        String cpu = scanner.nextLine();
        System.out.print("Memoria RAM (GB): ");
        int ram = scanner.nextInt();
        System.out.print("Almacenamiento (GB): ");
        int disco = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Sistema Operativo: ");
        String so = scanner.nextLine();
        producto = new Laptop(nombre, precio, stock, cpu, ram, disco, so);
        break;
      case 2:
        System.out.print("Marca: ");
        String marca = scanner.nextLine();
        System.out.print("Memoria RAM (GB): ");
        int ramS = scanner.nextInt();
        System.out.print("Almacenamiento (GB): ");
        int discoS = scanner.nextInt();
        System.out.print("Tamaño pantalla (pulgadas): ");
        double pantalla = scanner.nextDouble();
        scanner.nextLine();
        producto = new Smartphone(nombre, precio, stock, marca, ramS, discoS, pantalla);
        break;
      default:
        producto = new Producto(nombre, precio, stock);
        break;
    }

    productos.add(producto);
    System.out.println("Producto agregado exitosamente con ID: " + producto.getId());
  }

  public void listarProductos() {
    mostrarProductos();
  }

  public void editarProducto() {
    if (productos.isEmpty()) {
      System.out.println("No hay productos para actualizar.");
      return;
    }

    System.out.print("Ingrese el ID del producto a actualizar: ");
    int id = scanner.nextInt();
    scanner.nextLine();

    Producto producto = getProducto(id);
    if (producto == null) {
      System.out.println("No existe un producto con ese ID.");
      return;
    }

    System.out.println("Producto actual: " + producto.getNombre() +
        " | Precio: $" + producto.getPrecio() +
        " | Stock: " + producto.getStock());

    System.out.print("Ingrese el nuevo precio: ");
    double nuevoPrecio = scanner.nextDouble();

    System.out.print("Ingrese el nuevo stock: ");
    int nuevoStock = scanner.nextInt();
    scanner.nextLine();

    if (actualizarProducto(id, nuevoPrecio, nuevoStock)) {
      System.out.println("Producto actualizado correctamente.");
    } else {
      System.out.println("No se pudo actualizar el producto.");
    }
  }

  public boolean removeProductoPorId(int id) {
    if (productos.isEmpty()) {
      System.out.println("No hay productos cargados.");
      return false;
    }

    Producto producto = getProducto(id);
    if (producto == null) {
      System.out.println("No existe un producto con ese ID.");
      return false;
    }

    System.out.println("¿Seguro que deseas eliminar el producto: "
        + producto.getNombre() + " (ID " + producto.getId() + ")? (S/N)");
    String respuesta = scanner.nextLine().trim().toUpperCase();

    if (respuesta.equals("S")) {
      productos.remove(producto);
      System.out.println("Producto eliminado correctamente.");
      return true;
    } else {
      System.out.println("Eliminacion cancelada.");
      return false;
    }
  }

  public Producto getProducto(int id) {
    for (Producto p : productos) {
      if (p.getId() == id) {
        return p;
      }
    }
    return null;
  }

  public void mostrarProductos() {
    if (productos.isEmpty()) {
      System.out.println("No hay productos registrados.");
      return;
    }

    System.out.println("==================================");
    System.out.println("     LISTADO DE PRODUCTOS");
    System.out.println("==================================");

    for (Producto p : productos) {
      System.out.println(p.toString());
    }

    System.out.println("==================================");
  }

  public boolean actualizarProducto(int id, double nuevoPrecio, int nuevoStock) {
    Producto p = getProducto(id);
    if (p == null) {
      System.out.println("Error: ID fuera de rango.");
      return false;
    }

    if (nuevoPrecio >= 0) {
      p.setPrecio(nuevoPrecio);
    } else {
      System.out.println("Precio invalido, debe ser mayor o igual a 0.");
      return false;
    }

    if (nuevoStock >= 0) {
      p.setStock(nuevoStock);
    } else {
      System.out.println("Stock invalido, debe ser mayor o igual a 0.");
      return false;
    }

    return true;
  }

  public ArrayList<Producto> getProductos() {
    return productos;
  }

  // === Persistencia JSON ===
  public void guardarProductosEnJSON(String archivo) {
    Gson gson = new Gson();
    try (FileWriter writer = new FileWriter(archivo)) {
      gson.toJson(productos, writer);
    } catch (IOException e) {
      System.out.println("Error guardando productos: " + e.getMessage());
    }
  }


  public void cargarProductosDesdeJSON(String archivo) {
    Gson gson = new Gson();
    try (FileReader reader = new FileReader(archivo)) {
      productos = gson.fromJson(reader, new TypeToken<ArrayList<Producto>>() {
      }.getType());
      if (productos == null) {
        productos = new ArrayList<>();
      }
    } catch (IOException e) {
      System.out.println("No se pudo cargar productos, se creara uno nuevo.");
      productos = new ArrayList<>();
    }
  }
}
