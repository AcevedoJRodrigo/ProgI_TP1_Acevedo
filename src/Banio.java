import java.util.logging.Logger;

public class Banio implements Servicio {
  private static final Logger logger = Logger.getLogger(Banio.class.getName());

  public void aplicar() {
    logger.info("Baño aplicado.");
  }

  public double calcularPrecio(Mascota m) {
    if (m instanceof Perro) {
      return 1400;
    } else {
      return 1100;
    }
  }
}
