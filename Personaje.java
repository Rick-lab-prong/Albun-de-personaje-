package proyecto;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public abstract class Personaje {
    private String nombre;
    private int salud;
    private int daño;
    private String habilidad;
    private String urlImagen;
    private Categoria categoria;

    public Personaje(String nombre, int salud, int daño, String habilidad, String urlImagen, Categoria categoria) {
        this.nombre = nombre;
        this.salud = salud;
        this.daño = daño;
        this.habilidad = habilidad;
        this.urlImagen = urlImagen;
        this.categoria = categoria;
    }

    public String getNombre() { return nombre; }
    public int getSalud() { return salud; }
    public int getDaño() { return daño; }
    public String getHabilidad() { return habilidad; }
    public Categoria getCategoria() { return categoria; }

    public abstract String mostrarInfo();

    // Método con tamaño por defecto
    public ImageIcon getImagen() {
        return getImagen(400, 405);
    }

    public ImageIcon getImagen(int ancho, int alto) {
        try {
            URL url = new URL(urlImagen);
            ImageIcon icon = new ImageIcon(url);
            Image img = icon.getImage().getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);
            return new ImageIcon(img);
        } catch (Exception e) {
            System.out.println("Error cargando imagen de: " + urlImagen);
            return new ImageIcon();
        }
    }
}
