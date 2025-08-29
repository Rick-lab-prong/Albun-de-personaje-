package proyecto;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class AlbumPersonajes extends JFrame {
    private JTextArea areaTexto;
    private JLabel etiquetaImagen;
    private ArrayList<Personaje> personajes;
    private ArrayList<Personaje> filtrados; 
    private int indice = 0;

    // Panel dinámico para listas completas
    private JPanel panelLista;

    public AlbumPersonajes() {
        setTitle("Álbum de Personajes Famosos");
        setSize(700, 750);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.LIGHT_GRAY);

        // Lista principal con todos los personajes
        personajes = new ArrayList<>();
        personajes.add(new IronMan());
        personajes.add(new LaraCroft());
        personajes.add(new Goku());
        personajes.add(new DarthVader());
        personajes.add(new MasterChief());
        personajes.add(new CapitanAmerica());
        filtrados = new ArrayList<>(personajes);

        areaTexto = new JTextArea();
        areaTexto.setEditable(false);
        areaTexto.setFont(new Font("Arial", Font.BOLD, 14));
        areaTexto.setLineWrap(true);
        areaTexto.setWrapStyleWord(true);

        etiquetaImagen = new JLabel("", JLabel.CENTER);

        // Panel de navegación de botones
        JButton btnAnterior = new JButton("Anterior");
        JButton btnSiguiente = new JButton("Siguiente");
        JButton btnJugadores = new JButton("Ver Jugadores");
        JButton btnEnemigos = new JButton("Ver Enemigos");
        JButton btnTodos = new JButton("Ver Todos"); // 👈 nuevo

        btnAnterior.setBackground(Color.CYAN);
        btnSiguiente.setBackground(Color.BLUE);
        btnJugadores.setBackground(Color.GREEN);
        btnEnemigos.setBackground(Color.RED);
        btnTodos.setBackground(Color.ORANGE);

        btnAnterior.addActionListener(e -> mostrarAnterior());
        btnSiguiente.addActionListener(e -> mostrarSiguiente());
        btnJugadores.addActionListener(e -> mostrarTodos(Categoria.JUGADOR));
        btnEnemigos.addActionListener(e -> mostrarTodos(Categoria.ENEMIGO));
        btnTodos.addActionListener(e -> mostrarTodosLosPersonajes());

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnAnterior);
        panelBotones.add(btnSiguiente);
        panelBotones.add(btnJugadores);
        panelBotones.add(btnEnemigos);
        panelBotones.add(btnTodos);

        // Panel dinámico para mostrar listas
        panelLista = new JPanel();
        panelLista.setLayout(new BoxLayout(panelLista, BoxLayout.Y_AXIS));

        add(panelBotones, BorderLayout.NORTH);
        add(new JScrollPane(areaTexto), BorderLayout.SOUTH);
        add(etiquetaImagen, BorderLayout.CENTER); // empieza mostrando 1 personaje

        mostrarPersonaje(indice); 
    }

    private void mostrarPersonaje(int index) {
        getContentPane().remove(panelLista); // limpiar lista
        add(etiquetaImagen, BorderLayout.CENTER); // volver a poner la vista individual

        if (index >= 0 && index < filtrados.size()) {
            Personaje p = filtrados.get(index);
            areaTexto.setText(p.mostrarInfo());
            etiquetaImagen.setIcon(p.getImagen());
            etiquetaImagen.setBorder(BorderFactory.createLineBorder(Color.black, 4));
        }

        revalidate();
        repaint();
    }

    private void mostrarAnterior() {
        if (indice > 0) {
            indice--;
            mostrarPersonaje(indice);
        }
    }

    private void mostrarSiguiente() {
        if (indice < filtrados.size() - 1) {
            indice++;
            mostrarPersonaje(indice);
        }
    }

    // 🔹 Mostrar lista filtrada (jugadores o enemigos)
    private void mostrarTodos(Categoria categoria) {
        mostrarListaFiltrada(p -> p.getCategoria() == categoria);
    }

    // 🔹 Mostrar todos los personajes
    private void mostrarTodosLosPersonajes() {
        mostrarListaFiltrada(p -> true);
    }

    // 🔹 Método genérico para mostrar listas en el centro
    private void mostrarListaFiltrada(java.util.function.Predicate<Personaje> filtro) {
        getContentPane().remove(etiquetaImagen); // quitamos la vista individual
        panelLista.removeAll();
        areaTexto.setText("");  

        for (Personaje p : personajes) {
            if (filtro.test(p)) {
                JPanel panelItem = new JPanel(new BorderLayout());
                panelItem.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
                panelItem.setBackground(Color.WHITE);

                JLabel img = new JLabel(p.getImagen(150, 150));
                JTextArea info = new JTextArea(p.mostrarInfo());
                info.setEditable(false);
                info.setFont(new Font("Arial", Font.PLAIN, 12));

                panelItem.add(img, BorderLayout.WEST);
                panelItem.add(info, BorderLayout.CENTER);

                panelLista.add(panelItem);
            }
        }

        add(new JScrollPane(panelLista), BorderLayout.CENTER); // 👈 ocupa TODO el centro
        revalidate();
        repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AlbumPersonajes().setVisible(true));
    }
}
