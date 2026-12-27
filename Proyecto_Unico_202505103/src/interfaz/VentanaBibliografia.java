/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interfaz;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import logica.SistemaBiblioteca;
import modelo.Bibliografia;
import modelo.Libro;
import modelo.Revista;
import modelo.Tesis;

// Gestion de bibliografia: registro manual y carga masiva CSV con arreglos primitivos
public class VentanaBibliografia extends JDialog {

    private SistemaBiblioteca sistemaBiblioteca;
    private VentanaPrincipal ventanaPrincipal;

    private JTable tablaBibliografias;
    private DefaultTableModel modeloTabla;

    private JComboBox<String> comboTipo;
    private JTextField campoAutor;
    private JTextField campoTitulo;
    private JTextField campoEdicion;
    private JTextField campoPalabrasClave;
    private JTextField campoDescripcion;
    private JTextField campoTemas;
    private JTextField campoFrecuencia;
    private JTextField campoEjemplares;
    private JTextField campoArea;
    private JTextField campoCopias;

    private JButton botonAgregar;
    private JButton botonCargarCsv;
    private JButton botonLimpiar;

    public VentanaBibliografia(VentanaPrincipal ventanaPrincipal, SistemaBiblioteca sistemaBiblioteca) {
        super(ventanaPrincipal, "Gestión de Bibliografía", true);
        this.ventanaPrincipal = ventanaPrincipal;
        this.sistemaBiblioteca = sistemaBiblioteca;

        configurarVentana();
        inicializarComponentes();
        actualizarCamposPorTipo();
        refrescarTabla();
    }

    private void configurarVentana() {
        setSize(1020, 610);
        setLayout(null);
        setLocationRelativeTo(ventanaPrincipal);
        setResizable(false);
        getContentPane().setBackground(Color.WHITE);
    }

    private void inicializarComponentes() {
        JLabel tituloPanel = new JLabel("Catálogo Bibliográfico (Manual + CSV)");
        tituloPanel.setFont(new Font("Arial", Font.BOLD, 20));
        tituloPanel.setBounds(25, 15, 450, 30);
        add(tituloPanel);

        String[] columnas = {"Tipo", "Título", "Autor", "Edición", "Disp./Exist."};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tablaBibliografias = new JTable(modeloTabla);
        JScrollPane scrollTabla = new JScrollPane(tablaBibliografias);
        scrollTabla.setBounds(25, 55, 540, 440);
        add(scrollTabla);

        int xEtiq = 585;
        int xCamp = 725;
        int ancho = 260;
        int y = 55;

        add(crearEtiqueta("Tipo:", xEtiq, y));
        comboTipo = new JComboBox<>(new String[]{"libro", "revista", "tesis"});
        comboTipo.setBounds(xCamp, y, ancho, 28);
        add(comboTipo);

        y += 38;
        add(crearEtiqueta("Título:", xEtiq, y));
        campoTitulo = crearCampo(xCamp, y, ancho);
        add(campoTitulo);

        y += 38;
        add(crearEtiqueta("Autor:", xEtiq, y));
        campoAutor = crearCampo(xCamp, y, ancho);
        add(campoAutor);

        y += 38;
        add(crearEtiqueta("Edición:", xEtiq, y));
        campoEdicion = crearCampo(xCamp, y, ancho);
        add(campoEdicion);

        y += 38;
        add(crearEtiqueta("Palabras clave:", xEtiq, y));
        campoPalabrasClave = crearCampo(xCamp, y, ancho);
        add(campoPalabrasClave);

        y += 38;
        add(crearEtiqueta("Descripción:", xEtiq, y));
        campoDescripcion = crearCampo(xCamp, y, ancho);
        add(campoDescripcion);

        y += 38;
        add(crearEtiqueta("Temas:", xEtiq, y));
        campoTemas = crearCampo(xCamp, y, ancho);
        add(campoTemas);

        y += 38;
        add(crearEtiqueta("Frecuencia:", xEtiq, y));
        campoFrecuencia = crearCampo(xCamp, y, ancho);
        add(campoFrecuencia);

        y += 38;
        add(crearEtiqueta("Ejemplares:", xEtiq, y));
        campoEjemplares = crearCampo(xCamp, y, ancho);
        add(campoEjemplares);

        y += 38;
        add(crearEtiqueta("Área académica:", xEtiq, y));
        campoArea = crearCampo(xCamp, y, ancho);
        add(campoArea);

        y += 38;
        add(crearEtiqueta("Copias:", xEtiq, y));
        campoCopias = crearCampo(xCamp, y, ancho);
        add(campoCopias);

        botonAgregar = new JButton("Agregar Manual");
        botonAgregar.setBounds(25, 515, 165, 38);
        add(botonAgregar);

        botonCargarCsv = new JButton("Carga Masiva CSV");
        botonCargarCsv.setBounds(205, 515, 180, 38);
        add(botonCargarCsv);

        botonLimpiar = new JButton("Limpiar");
        botonLimpiar.setBounds(400, 515, 165, 38);
        add(botonLimpiar);

        comboTipo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                actualizarCamposPorTipo();
            }
        });

        botonAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                agregarBibliografiaManual();
            }
        });

        botonCargarCsv.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                importarCsv();
            }
        });

        botonLimpiar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                limpiarCampos();
            }
        });
    }

    private JLabel crearEtiqueta(String texto, int x, int y) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font("Arial", Font.PLAIN, 13));
        etiqueta.setBounds(x, y, 135, 28);
        return etiqueta;
    }

    private JTextField crearCampo(int x, int y, int ancho) {
        JTextField campo = new JTextField();
        campo.setFont(new Font("Arial", Font.PLAIN, 13));
        campo.setBounds(x, y, ancho, 28);
        return campo;
    }

    private void actualizarCamposPorTipo() {
        String tipo = (String) comboTipo.getSelectedItem();
        boolean esRevista = "revista".equalsIgnoreCase(tipo);
        boolean esTesis = "tesis".equalsIgnoreCase(tipo);

        campoFrecuencia.setEnabled(esRevista);
        campoEjemplares.setEnabled(esRevista);
        campoArea.setEnabled(esTesis);

        if (!esRevista) {
            campoFrecuencia.setText("");
            campoEjemplares.setText("");
        }
        if (!esTesis) {
            campoArea.setText("");
        }
    }

    private void refrescarTabla() {
        modeloTabla.setRowCount(0);
        Bibliografia[] lista = sistemaBiblioteca.getBibliografiasRegistradas();
        int total = sistemaBiblioteca.getCantidadBibliografias();

        for (int i = 0; i < total; i++) {
            Bibliografia b = lista[i];
            if (b != null) {
                Object[] fila = {
                    b.getTipoBibliografia(),
                    b.getTitulo(),
                    b.getAutor(),
                    b.getNumeroEdicion(),
                    b.getCopiasDisponibles() + "/" + b.getCopiasExistentes()
                };
                modeloTabla.addRow(fila);
            }
        }
    }

    private String[] separarLista(String texto, String separador) {
        if (texto == null || texto.trim().isEmpty()) {
            return new String[0];
        }
        String[] partes = texto.split(separador);
        for (int i = 0; i < partes.length; i++) {
            partes[i] = partes[i].trim();
        }
        return partes;
    }

    private void agregarBibliografiaManual() {
        String tipo = (String) comboTipo.getSelectedItem();
        String titulo = campoTitulo.getText().trim();
        String autor = campoAutor.getText().trim();

        if (titulo.isEmpty() || autor.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Completa al menos título y autor.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int edicion = parsearEnteroSeguro(campoEdicion.getText().trim(), 1);
        int copias = Math.max(1, parsearEnteroSeguro(campoCopias.getText().trim(), 1));
        String[] palabras = separarLista(campoPalabrasClave.getText(), ",");
        String descripcion = campoDescripcion.getText().trim();
        String[] temas = separarLista(campoTemas.getText(), ",");

        Bibliografia nueva = construirBibliografia(
                tipo, autor, titulo, edicion, palabras, descripcion, temas,
                campoFrecuencia.getText().trim(),
                parsearEnteroSeguro(campoEjemplares.getText().trim(), 0),
                campoArea.getText().trim(),
                copias, copias
        );

        if (!sistemaBiblioteca.registrarBibliografia(nueva)) {
            JOptionPane.showMessageDialog(this, "Límite de 200 bibliografías alcanzado.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        refrescarTabla();
        limpiarCampos();
        JOptionPane.showMessageDialog(this, "Bibliografía registrada.");
    }

    private void importarCsv() {
        JFileChooser selector = new JFileChooser();
        int opcion = selector.showOpenDialog(this);
        if (opcion != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File archivo = selector.getSelectedFile();
        int cargados = 0;
        int omitidos = 0;

        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue;
                }
                // Formato esperado separado por ';':
                // tipo;autor;titulo;edicion;palabras(|);descripcion;temas(|);frecuencia;ejemplares;area;copias
                String[] campos = linea.split(";", -1);
                if (campos.length < 11) {
                    omitidos++;
                    continue;
                }

                String tipo = campos[0].trim().toLowerCase();
                String autor = campos[1].trim();
                String titulo = campos[2].trim();
                int edicion = parsearEnteroSeguro(campos[3].trim(), 1);
                String[] palabras = separarLista(campos[4], "\\|");
                String descripcion = campos[5].trim();
                String[] temas = separarLista(campos[6], "\\|");
                String frecuencia = campos[7].trim();
                int ejemplares = parsearEnteroSeguro(campos[8].trim(), 0);
                String area = campos[9].trim();
                int copias = Math.max(1, parsearEnteroSeguro(campos[10].trim(), 1));

                Bibliografia item = construirBibliografia(
                        tipo, autor, titulo, edicion, palabras, descripcion, temas,
                        frecuencia, ejemplares, area, copias, copias
                );

                if (sistemaBiblioteca.registrarBibliografia(item)) {
                    cargados++;
                } else {
                    omitidos++;
                }
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error leyendo CSV: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        refrescarTabla();
        JOptionPane.showMessageDialog(
                this,
                "Importación finalizada.\nCargados: " + cargados + "\nOmitidos: " + omitidos
        );
    }

    private Bibliografia construirBibliografia(
            String tipo, String autor, String titulo, int edicion,
            String[] palabras, String descripcion, String[] temas,
            String frecuencia, int ejemplares, String area,
            int copiasExistentes, int copiasDisponibles) {

        if ("revista".equalsIgnoreCase(tipo)) {
            return new Revista(autor, titulo, edicion, palabras, descripcion, temas,
                    frecuencia, ejemplares, copiasExistentes, copiasDisponibles);
        }
        if ("tesis".equalsIgnoreCase(tipo)) {
            return new Tesis(autor, titulo, edicion, palabras, descripcion, temas,
                    area, copiasExistentes, copiasDisponibles);
        }
        return new Libro(autor, titulo, edicion, palabras, descripcion, temas,
                copiasExistentes, copiasDisponibles);
    }

    private int parsearEnteroSeguro(String texto, int valorPorDefecto) {
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException ex) {
            return valorPorDefecto;
        }
    }

    private void limpiarCampos() {
        campoTitulo.setText("");
        campoAutor.setText("");
        campoEdicion.setText("");
        campoPalabrasClave.setText("");
        campoDescripcion.setText("");
        campoTemas.setText("");
        campoFrecuencia.setText("");
        campoEjemplares.setText("");
        campoArea.setText("");
        campoCopias.setText("");
        comboTipo.setSelectedIndex(0);
        actualizarCamposPorTipo();
    }
}