import java.util.logging.Logger;

public abstract class Mascota {
  private static final Logger logger = Logger.getLogger(Mascota.class.getName());

  private String id;
  private String nombre;
  private int edad;
  private String raza;
  private String comportamiento;

  public Mascota(String id, String nombre, int edad, String raza, String comportamiento) {
    this.id = id;
    this.nombre = nombre;
    this.edad = edad;
    this.raza = raza;
    this.comportamiento = comportamiento;
  }

  public String getNombre() {
    return nombre;
  }

  public String getId() {
    return id;
  }

  public abstract String getTipo();

  public void mostrarFicha() {
    logger.info(getTipo() + " - " + nombre + ", " + raza + " (" + edad + " años) [" + comportamiento + "]");
  }
}
