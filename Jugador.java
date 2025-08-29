package proyecto;

public class Jugador extends Personaje {
    public Jugador(String nombre, int salud, int daño, String habilidad, String urlImagen) {
        super(nombre, salud, daño, habilidad, urlImagen, Categoria.JUGADOR);
    }

    @Override
    public String mostrarInfo() {
        return "Jugador: " + getNombre() +
               "\nSalud: " + getSalud() +
               "\nDaño: " + getDaño() +
               "\nHabilidad: " + getHabilidad();
    }
}
