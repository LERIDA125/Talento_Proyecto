public class Producto {

  // 🔹 Contador global, compartido por todas las instancias
  private static int contador = 0;

  private int id;
  private String nombre;
  private double precio;
  private int stock;

  // 🔹 Constructor sin ID manual, se autogenera
  public Producto(String nombre, double precio, int stock) {
    this.id = ++contador; // se incrementa el contador y se asigna como ID
    this.nombre = nombre;
    this.precio = precio;
    this.stock = stock;
  }

  // 🔹 Getters y setters
  public int getId() {
    return id;
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public double getPrecio() {
    return precio;
  }

  public void setPrecio(double precio) {
    if (precio < 0) {
      System.out.println("El precio no puede ser negativo");
    } else {
      this.precio = precio;
    }
  }

  public int getStock() {
    return stock;
  }

  public void setStock(int stock) {
    if (stock < 0) {
      System.out.println("El stock no puede ser negativo");
    } else {
      this.stock = stock;
    }
  }

  public static int getContador() {
    return contador;
  }

  @Override
  public String toString() {
    return "ID: " + id + " | Nombre: " + nombre + " | Precio: " + precio + " | Stock: " + stock;
  }
}
