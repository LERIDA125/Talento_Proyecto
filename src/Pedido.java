import java.util.ArrayList;

public class Pedido {

  private static int contadorPedidos = 1;
  private int id;
  private ArrayList<LineaPedido> lineas;
  private double total;

  public Pedido() {
    this.id = contadorPedidos++;
    this.lineas = new ArrayList<>();
    this.total = 0.0;
  }

  public void agregarLinea(LineaPedido linea) {
    lineas.add(linea);
    total += linea.getSubtotal();
  }

  public int getId() {
    return id;
  }

  public ArrayList<LineaPedido> getLineas() {
    return lineas;
  }

  public double getTotal() {
    return total;
  }

  public void mostrarPedido() {
    System.out.println("==================================");
    System.out.println("PEDIDO ID: " + id);
    for (LineaPedido lp : lineas) {
      System.out.println(
          "Producto: " + lp.getProducto().getNombre() +
              " | Cantidad: " + lp.getCantidad() +
              " | Subtotal: $" + lp.getSubtotal());
    }
    System.out.println("TOTAL: $" + total);
    System.out.println("==================================");
  }
}
