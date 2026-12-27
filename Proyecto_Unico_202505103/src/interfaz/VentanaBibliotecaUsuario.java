/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interfaz;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import logica.SistemaBiblioteca;
import modelo.Bibliografia;
import modelo.Usuario;

// Vista de usuario: busqueda en catalogo, prestamos y devoluciones con arreglos primitivos
public class VentanaBibliotecaUsuario extends JDialog {

    private Bibliografia[] bibliografiasPrestadas = new Bibliografia[10];
    private SistemaBiblioteca sistemaBiblioteca;
    private VentanaPrincipal ventanaPrincipal;

    private JTextField campoBusqueda;
    private JComboBox<String> comboFiltroTipo;
    private JButton botonBuscar;
    private JButton botonLimpiarBusqueda;

    private JTable tablaCatalogo;
    private DefaultTableModel modeloCatalogo;

    private JTable tablaPrestamos;
    private DefaultTableModel modeloPrestamos;

    private JButton botonPrestar;
    private JButton botonDevolver;

    public VentanaBibliotecaUsuario(VentanaPrincipal ventanaPrincipal, SistemaBiblioteca sistemaBiblioteca) {
        super(ventanaPrincipal, "Biblioteca Virtual - Préstamos", true);
        this.ventanaPrincipal = ventanaPrincipal;
        this.sistemaBiblioteca = sistemaBiblioteca;

        configurarVentana();
        inicializarComponentes();
        refrescarCatalogo("");
        refrescarPrestamos();
    }

    private void configurarVentana() {
        setSize(980, 620);
        setLayout(null);
        setLocationRelativeTo(ventanaPrincipal);
        setResizable(false);
        getContentPane().setBackground(Color.WHITE);
    }

    private void inicializarComponentes() {
        JLabel titulo = new JLabel("Catálogo Disponible");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setBounds(25, 14, 280, 28);
        add(titulo);

        campoBusqueda = new JTextField();
        campoBusqueda.setBounds(25, 48, 340, 30);
        add(campoBusqueda);

        comboFiltroTipo = new JComboBox<>(new String[]{"todos", "libro", "revista", "tesis"});
        comboFiltroTipo.setBounds(375, 48, 130, 30);
        add(comboFiltroTipo);

        botonBuscar = new JButton("Buscar");
        botonBuscar.setBounds(515, 48, 105, 30);
        add(botonBuscar);

        botonLimpiarBusqueda = new JButton("Todos");
        botonLimpiarBusqueda.setBounds(630, 48, 95, 30);
        add(botonLimpiarBusqueda);

        String[] colsCatalogo = {"Tipo", "Título", "Autor", "Edición", "Disponibles"};
        modeloCatalogo = new DefaultTableModel(colsCatalogo, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        tablaCatalogo = new JTable(modeloCatalogo);
        JScrollPane scrollCatalogo = new JScrollPane(tablaCatalogo);
        scrollCatalogo.setBounds(25, 88, 920, 220);
        add(scrollCatalogo);

        botonPrestar = new JButton("Prestar Seleccionado");
        botonPrestar.setBounds(25, 318, 210, 36);
        add(botonPrestar);

        JLabel subtituloPrestamos = new JLabel("Mis Préstamos Actuales");
        subtituloPrestamos.setFont(new Font("Arial", Font.BOLD, 18));
        subtituloPrestamos.setBounds(25, 366, 300, 28);
        add(subtituloPrestamos);

        String[] colsPrestamos = {"Tipo", "Título", "Autor", "Edición"};
        modeloPrestamos = new DefaultTableModel(colsPrestamos, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        tablaPrestamos = new JTable(modeloPrestamos);
        JScrollPane scrollPrestamos = new JScrollPane(tablaPrestamos);
        scrollPrestamos.setBounds(25, 400, 920, 135);
        add(scrollPrestamos);

        botonDevolver = new JButton("Devolver Préstamo");
        botonDevolver.setBounds(25, 545, 210, 36);
        add(botonDevolver);

        botonBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                refrescarCatalogo(campoBusqueda.getText().trim().toLowerCase());
            }
        });

        botonLimpiarBusqueda.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                campoBusqueda.setText("");
                comboFiltroTipo.setSelectedIndex(0);
                refrescarCatalogo("");
            }
        });

        botonPrestar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                prestarSeleccionado();
            }
        });

        botonDevolver.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                devolverSeleccionado();
            }
        });
    }

    private void refrescarCatalogo(String textoFiltro) {
        modeloCatalogo.setRowCount(0);
        String filtroTipo = (String) comboFiltroTipo.getSelectedItem();

        Bibliografia[] lista = sistemaBiblioteca.getBibliografiasRegistradas();
        int total = sistemaBiblioteca.getCantidadBibliografias();

        for (int i = 0; i < total; i++) {
            Bibliografia b = lista[i];
            if (b == null) {
                continue;
            }

            boolean coincideTipo = "todos".equalsIgnoreCase(filtroTipo)
                    || b.getTipoBibliografia().equalsIgnoreCase(filtroTipo);

            String tituloMinuscula = b.getTitulo() == null ? "" : b.getTitulo().toLowerCase();
            String autorMinuscula = b.getAutor() == null ? "" : b.getAutor().toLowerCase();
            boolean coincideTexto = textoFiltro.isEmpty()
                    || tituloMinuscula.contains(textoFiltro)
                    || autorMinuscula.contains(textoFiltro);

            if (coincideTipo && coincideTexto) {
                Object[] fila = {
                    b.getTipoBibliografia(),
                    b.getTitulo(),
                    b.getAutor(),
                    b.getNumeroEdicion(),
                    b.getCopiasDisponibles()
                };
                modeloCatalogo.addRow(fila);
            }
        }
    }

    private void refrescarPrestamos() {
        modeloPrestamos.setRowCount(0);
        Usuario actual = sistemaBiblioteca.getUsuarioEnSesion();
        if (actual == null) {
            return;
        }

        Bibliografia[] prestamos = actual.getBibliografiasPrestadas();
        if (prestamos == null) {
            return;
        }

        for (Bibliografia b : prestamos) {
            if (b != null) {
                Object[] fila = {
                    b.getTipoBibliografia(),
                    b.getTitulo(),
                    b.getAutor(),
                    b.getNumeroEdicion()
                };
                modeloPrestamos.addRow(fila);
            }
        }
    }

    private void prestarSeleccionado() {
        Usuario actual = sistemaBiblioteca.getUsuarioEnSesion();
        if (actual == null) {
            JOptionPane.showMessageDialog(this, "Inicia sesión para realizar préstamos.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int fila = tablaCatalogo.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un ítem del catálogo.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String titulo = modeloCatalogo.getValueAt(fila, 1).toString();
        String autor = modeloCatalogo.getValueAt(fila, 2).toString();
        Bibliografia item = buscarEnCatalogo(titulo, autor);

        if (item == null || item.getCopiasDisponibles() <= 0) {
            JOptionPane.showMessageDialog(this, "No hay copias disponibles.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!agregarPrestamoEnUsuario(actual, item)) {
            JOptionPane.showMessageDialog(this, "Alcanzaste el límite de préstamos permitidos.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        item.setCopiasDisponibles(item.getCopiasDisponibles() - 1);
        refrescarCatalogo(campoBusqueda.getText().trim().toLowerCase());
        refrescarPrestamos();
        JOptionPane.showMessageDialog(this, "Préstamo registrado.");
    }

    private void devolverSeleccionado() {
        Usuario actual = sistemaBiblioteca.getUsuarioEnSesion();
        if (actual == null) {
            return;
        }

        int fila = tablaPrestamos.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un préstamo para devolver.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String titulo = modeloPrestamos.getValueAt(fila, 1).toString();
        String autor = modeloPrestamos.getValueAt(fila, 2).toString();
        Bibliografia item = buscarEnCatalogo(titulo, autor);

        if (!removerPrestamoEnUsuario(actual, titulo, autor)) {
            JOptionPane.showMessageDialog(this, "No se pudo devolver el préstamo.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (item != null && item.getCopiasDisponibles() < item.getCopiasExistentes()) {
            item.setCopiasDisponibles(item.getCopiasDisponibles() + 1);
        }

        refrescarCatalogo(campoBusqueda.getText().trim().toLowerCase());
        refrescarPrestamos();
        JOptionPane.showMessageDialog(this, "Devolución registrada.");
    }

    private boolean agregarPrestamoEnUsuario(Usuario usuario, Bibliografia item) {
        Bibliografia[] prestamos = usuario.getBibliografiasPrestadas();
        if (prestamos == null) {
            return false;
        }
        for (int i = 0; i < prestamos.length; i++) {
            if (prestamos[i] == null) {
                prestamos[i] = item;
                return true;
            }
        }
        return false;
    }

    private boolean removerPrestamoEnUsuario(Usuario usuario, String titulo, String autor) {
        Bibliografia[] prestamos = usuario.getBibliografiasPrestadas();
        if (prestamos == null) {
            return false;
        }
        for (int i = 0; i < prestamos.length; i++) {
            Bibliografia actual = prestamos[i];
            if (actual != null && titulo.equals(actual.getTitulo()) && autor.equals(actual.getAutor())) {
                for (int j = i; j < prestamos.length - 1; j++) {
                    prestamos[j] = prestamos[j + 1];
                }
                prestamos[prestamos.length - 1] = null;
                return true;
            }
        }
        return false;
    }

    private Bibliografia buscarEnCatalogo(String titulo, String autor) {
        Bibliografia[] lista = sistemaBiblioteca.getBibliografiasRegistradas();
        int total = sistemaBiblioteca.getCantidadBibliografias();
        for (int i = 0; i < total; i++) {
            Bibliografia b = lista[i];
            if (b != null && titulo.equals(b.getTitulo()) && autor.equals(b.getAutor())) {
                return b;
            }
        }
        return null;
    }
}