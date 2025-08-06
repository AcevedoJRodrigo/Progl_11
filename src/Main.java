import java.time.LocalDateTime;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
  public static void main(String[] args) {

    Mascota m1 = new Mascota("Luna", Especie.PERRO, "Caniche", 4, "Sofía");
    Servicio s1 = new Servicio(TipoServicio.BANO, "Baño con shampoo neutro", 30, 1500.0);
    Turno t1 = new Turno(LocalDateTime.of(2025, 7, 5, 14, 30), EstadoTurno.PROGRAMADO, m1, s1);

    m1.mostrarDatos();
    s1.mostrarDatos();
    t1.mostrarDatos();


  }
}