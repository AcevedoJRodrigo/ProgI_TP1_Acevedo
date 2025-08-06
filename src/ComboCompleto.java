public class ComboCompleto implements Servicio {
  private Servicio b = new Banio();
  private Servicio c = new CortePelo();
  private Servicio l = new LimpiezaOidos();

  public void aplicar() {
    b.aplicar();
    c.aplicar();
    l.aplicar();
  }

  public double calcularPrecio(Mascota m) {
    double total = b.calcularPrecio(m) + c.calcularPrecio(m) + l.calcularPrecio(m);
    return total - 400;
  }
}
