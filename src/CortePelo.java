import java.util.logging.Logger;

public class CortePelo implements Servicio {
  private static final Logger logger = Logger.getLogger(CortePelo.class.getName());

  public void aplicar() {
    logger.info("Corte aplicado.");
  }

  public double calcularPrecio(Mascota m) {
    return m instanceof Perro ? 1800 : 1500;
  }
}
