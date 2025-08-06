import java.time.LocalDate;
import java.util.logging.Logger;

public class Turno {
  private static final Logger logger = Logger.getLogger(Turno.class.getName());

  private Mascota mascota;
  private Duenio duenio;
  private Servicio servicio;
  private LocalDate fecha;

  public Turno(Mascota mascota, Duenio duenio, Servicio servicio, LocalDate fecha) {
    this.mascota = mascota;
    this.duenio = duenio;
    this.servicio = servicio;
    this.fecha = fecha;
  }

  public void confirmar() {
    logger.info("Confirmando turno para " + mascota.getNombre() + " el " + fecha);
    servicio.aplicar();
  }

  public void mostrarDetalle() {
    logger.info("----- Turno -----");
    mascota.mostrarFicha();
    logger.info("Dueño: " + duenio.getNombre());
    logger.info("Fecha: " + fecha.toString());
    logger.info("Total: $" + servicio.calcularPrecio(mascota));
  }
}
