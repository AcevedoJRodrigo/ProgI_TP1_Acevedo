import java.time.LocalDate;
import java.util.logging.Logger;

public class Main {
  private static final Logger logger = Logger.getLogger(Main.class.getName());

  public static void main(String[] args) {
    Duenio d1 = new Duenio("Sofía", "111111111");
    Duenio d2 = new Duenio("Martín", "222222222");

    Mascota m1 = new Perro("M001", "Toby", 4, "Golden", "Bueno");
    Mascota m2 = new Gato("M002", "Luna", 2, "Persa", "Tímido");

    d1.agregarMascota(m1);
    d2.agregarMascota(m2);

    Servicio s1 = new Banio();
    Servicio s2 = new ComboCompleto();

    Turno t1 = new Turno(m1, d1, s1, LocalDate.of(2025, 8, 12));
    Turno t2 = new Turno(m2, d2, s2, LocalDate.of(2025, 8, 13));

    t1.confirmar();
    t1.mostrarDetalle();

    t2.confirmar();
    t2.mostrarDetalle();
  }
}
