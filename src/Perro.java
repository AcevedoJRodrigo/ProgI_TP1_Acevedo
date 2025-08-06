public class Perro extends Mascota {
  public Perro(String id, String nombre, int edad, String raza, String comportamiento) {
    super(id, nombre, edad, raza, comportamiento);
  }

  public String getTipo() {
    return "Perro";
  }
}
