public class Gato extends Mascota {
  public Gato(String id, String nombre, int edad, String raza, String comportamiento) {
    super(id, nombre, edad, raza, comportamiento);
  }

  public String getTipo() {
    return "Gato";
  }
}
