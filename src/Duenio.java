import java.util.logging.Logger;

public class Duenio {
  private static final Logger logger = Logger.getLogger(Duenio.class.getName());

  private String nombre;
  private String telefono;
  private Mascota[] mascotas = new Mascota[4];
  private int cantidad = 0;

  public Duenio(String nombre, String telefono) {
    this.nombre = nombre;
    this.telefono = telefono;
  }

  public void agregarMascota(Mascota m) {
    if (cantidad < mascotas.length) {
      mascotas[cantidad] = m;
      cantidad++;
    }
  }

  public String getNombre() {
    return nombre;
  }

  public void mostrarMascotas() {
    for (int i = 0; i < cantidad; i++) {
      mascotas[i].mostrarFicha();
    }
  }
}
