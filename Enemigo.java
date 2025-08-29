package proyecto;

public class Enemigo extends Personaje {
    private String tipo;

    public Enemigo(String nombre, int salud, int daño, String habilidad, String urlImagen, String tipo) {
        super(nombre, salud, daño, habilidad, urlImagen, Categoria.ENEMIGO);
        this.tipo = tipo;
    }

    public String getTipo() { return tipo; }

    @Override
    public String mostrarInfo() {
        return "Enemigo: " + getNombre() + 
               "\nTipo: " + tipo + 
               "\nSalud: " + getSalud() + 
               "\nDaño: " + getDaño() + 
               "\nHabilidad: " + getHabilidad();
    }
}
