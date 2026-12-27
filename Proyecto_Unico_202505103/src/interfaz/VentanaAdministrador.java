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
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import logica.SistemaBiblioteca;
import modelo.Usuario;

// Panel administrador con CRUD de usuarios usando arreglos primitivos
public class VentanaAdministrador extends JDialog {

    private SistemaBiblioteca sistemaBiblioteca;
    private VentanaPrincipal ventanaPrincipal;

    private JTable tablaUsuarios;
    private DefaultTableModel modeloTabla;

    private JTextField campoIdentificador;
    private JTextField campoNombre;
    private JTextField campoApellido;
    private JTextField campoNombreUsuario;
    private JComboBox<String> comboRol;
    private JPasswordField campoContrasena;

    private JButton botonCrear;
    private JButton botonCargarSeleccion;
    private JButton botonModificar;
    private JButton botonEliminar;
    private JButton botonLimpiar;

    public VentanaAdministrador(VentanaPrincipal ventanaPrincipal, SistemaBiblioteca sistemaBiblioteca) {
        super(ventanaPrincipal, "Panel Administrador - Usuarios", true);
        this.ventanaPrincipal = ventanaPrincipal;
        this.sistemaBiblioteca = sistemaBiblioteca;

        configurarVentana();
        inicializarComponentes();
        refrescarTablaUsuarios();
    }

    private void configurarVentana() {
        setSize(920, 560);
        setLayout(null);
        setLocationRelativeTo(ventanaPrincipal);
        setResizable(false);
        getContentPane().setBackground(Color.WHITE);
    }

    private void inicializarComponentes() {
        JLabel tituloPanel = new JLabel("Gestión de Usuarios (CRUD)");
        tituloPanel.setFont(new Font("Arial", Font.BOLD, 20));
        tituloPanel.setBounds(25, 15, 360, 30);
        add(tituloPanel);

        String[] columnas = {"ID", "Nombre", "Apellido", "Usuario", "Rol"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tablaUsuarios = new JTable(modeloTabla);
        JScrollPane desplazamientoTabla = new JScrollPane(tablaUsuarios);
        desplazamientoTabla.setBounds(25, 55, 520, 380);
        add(desplazamientoTabla);

        int xEtiqueta = 570;
        int xCampo = 695;
        int anchoCampo = 190;
        int yActual = 60;

        add(crearEtiqueta("Identificador:", xEtiqueta, yActual));
        campoIdentificador = crearCampo(xCampo, yActual, anchoCampo);
        add(campoIdentificador);

        yActual += 45;
        add(crearEtiqueta("Nombre:", xEtiqueta, yActual));
        campoNombre = crearCampo(xCampo, yActual, anchoCampo);
        add(campoNombre);

        yActual += 45;
        add(crearEtiqueta("Apellido:", xEtiqueta, yActual));
        campoApellido = crearCampo(xCampo, yActual, anchoCampo);
        add(campoApellido);

        yActual += 45;
        add(crearEtiqueta("Usuario:", xEtiqueta, yActual));
        campoNombreUsuario = crearCampo(xCampo, yActual, anchoCampo);
        add(campoNombreUsuario);

        yActual += 45;
        add(crearEtiqueta("Rol:", xEtiqueta, yActual));
        comboRol = new JComboBox<>(new String[]{"estudiante", "catedratico", "admin"});
        comboRol.setBounds(xCampo, yActual, anchoCampo, 30);
        add(comboRol);

        yActual += 45;
        add(crearEtiqueta("Contraseña:", xEtiqueta, yActual));
        campoContrasena = new JPasswordField();
        campoContrasena.setBounds(xCampo, yActual, anchoCampo, 30);
        add(campoContrasena);

        botonCrear = new JButton("Crear");
        botonCrear.setBounds(570, 350, 145, 36);
        add(botonCrear);

        botonCargarSeleccion = new JButton("Cargar Fila");
        botonCargarSeleccion.setBounds(735, 350, 150, 36);
        add(botonCargarSeleccion);

        botonModificar = new JButton("Modificar");
        botonModificar.setBounds(570, 398, 145, 36);
        add(botonModificar);

        botonEliminar = new JButton("Eliminar");
        botonEliminar.setBounds(735, 398, 150, 36);
        add(botonEliminar);

        botonLimpiar = new JButton("Limpiar Campos");
        botonLimpiar.setBounds(25, 455, 160, 36);
        add(botonLimpiar);

        botonCrear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                crearUsuario();
            }
        });

        botonCargarSeleccion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                cargarUsuarioSeleccionado();
            }
        });

        botonModificar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                modificarUsuario();
            }
        });

        botonEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                eliminarUsuario();
            }
        });

        botonLimpiar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                limpiarFormulario();
            }
        });
    }

    private JLabel crearEtiqueta(String texto, int x, int y) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font("Arial", Font.PLAIN, 14));
        etiqueta.setBounds(x, y, 120, 30);
        return etiqueta;
    }

    private JTextField crearCampo(int x, int y, int ancho) {
        JTextField campo = new JTextField();
        campo.setFont(new Font("Arial", Font.PLAIN, 14));
        campo.setBounds(x, y, ancho, 30);
        return campo;
    }

    private void refrescarTablaUsuarios() {
        modeloTabla.setRowCount(0);
        Usuario[] usuarios = sistemaBiblioteca.getUsuariosRegistrados();
        int total = sistemaBiblioteca.getCantidadUsuarios();

        for (int indice = 0; indice < total; indice++) {
            Usuario usuarioActual = usuarios[indice];
            if (usuarioActual != null) {
                Object[] fila = {
                    usuarioActual.getIdentificador(),
                    usuarioActual.getNombre(),
                    usuarioActual.getApellido(),
                    usuarioActual.getNombreUsuario(),
                    usuarioActual.getRol()
                };
                modeloTabla.addRow(fila);
            }
        }
    }

    private void crearUsuario() {
        String id = campoIdentificador.getText().trim();
        String nombre = campoNombre.getText().trim();
        String apellido = campoApellido.getText().trim();
        String nombreUsuario = campoNombreUsuario.getText().trim();
        String rol = (String) comboRol.getSelectedItem();
        String contrasena = new String(campoContrasena.getPassword());

        if (id.isEmpty() || nombre.isEmpty() || nombreUsuario.isEmpty() || contrasena.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Completa ID, nombre, usuario y contraseña.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (sistemaBiblioteca.existeUsuarioPorIdentificador(id)) {
            JOptionPane.showMessageDialog(this, "Ya existe un usuario con ese identificador.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Usuario nuevoUsuario = new Usuario(id, nombre, apellido, nombreUsuario, rol, contrasena);
        if (!sistemaBiblioteca.registrarUsuario(nuevoUsuario)) {
            JOptionPane.showMessageDialog(this, "No se pudo registrar (límite de 50 usuarios alcanzado).", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        refrescarTablaUsuarios();
        limpiarFormulario();
        JOptionPane.showMessageDialog(this, "Usuario creado correctamente.");
    }

    private void cargarUsuarioSeleccionado() {
        int filaSeleccionada = tablaUsuarios.getSelectedRow();
        if (filaSeleccionada < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un usuario en la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String idSeleccionado = modeloTabla.getValueAt(filaSeleccionada, 0).toString();
        Usuario usuarioEncontrado = sistemaBiblioteca.buscarUsuarioPorIdentificador(idSeleccionado);
        if (usuarioEncontrado == null) {
            return;
        }

        campoIdentificador.setText(usuarioEncontrado.getIdentificador());
        campoIdentificador.setEditable(false);
        campoNombre.setText(usuarioEncontrado.getNombre());
        campoApellido.setText(usuarioEncontrado.getApellido());
        campoNombreUsuario.setText(usuarioEncontrado.getNombreUsuario());
        comboRol.setSelectedItem(usuarioEncontrado.getRol());
        campoContrasena.setText(usuarioEncontrado.getContrasena());
    }

    private void modificarUsuario() {
        String id = campoIdentificador.getText().trim();
        Usuario usuarioEncontrado = sistemaBiblioteca.buscarUsuarioPorIdentificador(id);
        if (usuarioEncontrado == null) {
            JOptionPane.showMessageDialog(this, "Primero carga un usuario con 'Cargar Fila'.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String nombre = campoNombre.getText().trim();
        String nombreUsuario = campoNombreUsuario.getText().trim();
        String contrasena = new String(campoContrasena.getPassword());

        if (nombre.isEmpty() || nombreUsuario.isEmpty() || contrasena.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nombre, usuario y contraseña no pueden ir vacíos.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        usuarioEncontrado.setNombre(nombre);
        usuarioEncontrado.setApellido(campoApellido.getText().trim());
        usuarioEncontrado.setNombreUsuario(nombreUsuario);
        usuarioEncontrado.setRol((String) comboRol.getSelectedItem());
        usuarioEncontrado.setContrasena(contrasena);

        refrescarTablaUsuarios();
        limpiarFormulario();
        JOptionPane.showMessageDialog(this, "Usuario modificado correctamente.");
    }

    private void eliminarUsuario() {
        int filaSeleccionada = tablaUsuarios.getSelectedRow();
        if (filaSeleccionada < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un usuario para eliminar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String idSeleccionado = modeloTabla.getValueAt(filaSeleccionada, 0).toString();
        if ("admin".equals(idSeleccionado)) {
            JOptionPane.showMessageDialog(this, "No se puede eliminar el usuario admin.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (sistemaBiblioteca.eliminarUsuarioPorIdentificador(idSeleccionado)) {
            refrescarTablaUsuarios();
            limpiarFormulario();
            JOptionPane.showMessageDialog(this, "Usuario eliminado.");
        }
    }

    private void limpiarFormulario() {
        campoIdentificador.setText("");
        campoIdentificador.setEditable(true);
        campoNombre.setText("");
        campoApellido.setText("");
        campoNombreUsuario.setText("");
        comboRol.setSelectedIndex(0);
        campoContrasena.setText("");
        tablaUsuarios.clearSelection();
    }
}