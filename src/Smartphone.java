public class Smartphone extends Producto {

  private String marca;
  private int memoriaRam; // en GB
  private int almacenamiento; // en GB
  private double tamanioPantalla; // en pulgadas

  public Smartphone(String nombre, double precio, int stock, String marca, int memoriaRam,
      int almacenamiento, double tamanioPantalla) {
    super(nombre, precio, stock);
    this.marca = marca;
    this.memoriaRam = memoriaRam;
    this.almacenamiento = almacenamiento;
    this.tamanioPantalla = tamanioPantalla;
  }

  public String getMarca() {
    return marca;
  }

  public void setMarca(String marca) {
    this.marca = marca;
  }

  public int getMemoriaRam() {
    return memoriaRam;
  }

  public void setMemoriaRam(int memoriaRam) {
    this.memoriaRam = memoriaRam;
  }

  public int getAlmacenamiento() {
    return almacenamiento;
  }

  public void setAlmacenamiento(int almacenamiento) {
    this.almacenamiento = almacenamiento;
  }

  public double getTamanioPantalla() {
    return tamanioPantalla;
  }

  public void setTamanioPantalla(double tamanioPantalla) {
    this.tamanioPantalla = tamanioPantalla;
  }

  @Override
  public String toString() {
    return String.format(
        "ID: %d | Smartphone: %s | Precio: %.2f | Stock: %d | Marca: %s | RAM: %dGB | Almacenamiento: %dGB | Pantalla: %.1f''",
        getId(), getNombre(), getPrecio(), getStock(),
        marca, memoriaRam, almacenamiento, tamanioPantalla
    );
  }
}

