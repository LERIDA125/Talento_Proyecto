// Esta clase Hereda de la Clase Producto.

public class Laptop extends Producto {

  private String procesador;
  private int memoriaRam; // en GB
  private int almacenamiento; // en GB
  private String sistemaOperativo;

  public Laptop(String nombre, double precio, int stock, String procesador, int memoriaRam,
      int almacenamiento, String sistemaOperativo) {
    super(nombre, precio, stock);
    this.procesador = procesador;
    this.memoriaRam = memoriaRam;
    this.almacenamiento = almacenamiento;
    this.sistemaOperativo = sistemaOperativo;
  }

  public String getProcesador() {
    return procesador;
  }

  public void setProcesador(String procesador) {
    this.procesador = procesador;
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

  public String getSistemaOperativo() {
    return sistemaOperativo;
  }

  public void setSistemaOperativo(String sistemaOperativo) {
    this.sistemaOperativo = sistemaOperativo;
  }

  // Por medio de este override se logra redefinir el metodo heredado de la clase
  // objeto y por esto tener listo el mismo para ser invocado por un mostrar.
  @Override
  public String toString() {
    return String.format(
        "ID: %d | Laptop: %s | Precio: %.2f | Stock: %d | CPU: %s | RAM: %dGB | Almacenamiento: %dGB | SO: %s",
        getId(), getNombre(), getPrecio(), getStock(),
        procesador, memoriaRam, almacenamiento, sistemaOperativo
    );
  }
}
