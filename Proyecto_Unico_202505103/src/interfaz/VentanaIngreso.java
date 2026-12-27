/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interfaz;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import logica.SistemaBiblioteca;
import modelo.Usuario;

// [UBICACION-INGRESO] Ventana de autenticacion con validaciones del PDF[cite: 3, 4, 19]
public class VentanaIngreso extends JDialog {

    private SistemaBiblioteca sistemaBiblioteca;
    private VentanaPrincipal ventanaPrincipal;

    private JTextField campoUsuario;
    private JPasswordField campoContrasena;
    private JButton botonIngresar;
    private JButton botonCancelar;

    public VentanaIngreso(VentanaPrincipal ventanaPrincipal, SistemaBiblioteca sistemaBiblioteca) {
        super(ventanaPrincipal, "Login", true);
        this.ventanaPrincipal = ventanaPrincipal;
        this.sistemaBiblioteca = sistemaBiblioteca;

        configurarVentana();
        inicializarComponentes();
    }

    private void configurarVentana() {
        setSize(520, 290);
        setLayout(null);
        setLocationRelativeTo(ventanaPrincipal);
        setResizable(false);
        getContentPane().setBackground(Color.WHITE);
    }

    private void inicializarComponentes() {
        JLabel etiquetaUsuario = new JLabel("Usuario:");
        etiquetaUsuario.setFont(new Font("Arial", Font.PLAIN, 15));
        etiquetaUsuario.setBounds(35, 35, 120, 25);
        add(etiquetaUsuario);

        campoUsuario = new JTextField();
        campoUsuario.setFont(new Font("Arial", Font.PLAIN, 14));
        campoUsuario.setBounds(35, 65, 270, 32);
        add(campoUsuario);

        JLabel etiquetaContrasena = new JLabel("Contraseña:");
        etiquetaContrasena.setFont(new Font("Arial", Font.PLAIN, 15));
        etiquetaContrasena.setBounds(35, 110, 140, 25);
        add(etiquetaContrasena);

        campoContrasena = new JPasswordField();
        campoContrasena.setFont(new Font("Arial", Font.PLAIN, 14));
        campoContrasena.setBounds(35, 140, 270, 32);
        add(campoContrasena);

        botonIngresar = new JButton("Ingresar");
        botonIngresar.setBounds(35, 198, 125, 36);
        add(botonIngresar);

        botonCancelar = new JButton("Cancelar");
        botonCancelar.setBounds(178, 198, 127, 36);
        add(botonCancelar);

        JLabel etiquetaImagen = new JLabel();
        etiquetaImagen.setBounds(330, 35, 145, 175);
        cargarImagenCandado(etiquetaImagen);
        add(etiquetaImagen);

        botonIngresar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                procesarIngreso();
            }
        });

        botonCancelar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                limpiarCamposIngreso();
            }
        });
    }

    private void cargarImagenCandado(JLabel destino) {
        URL rutaRecurso = getClass().getResource("/imagen/candado_ingreso.png"); //[cite: 3, 27]
        if (rutaRecurso != null) {
            ImageIcon iconoOriginal = new ImageIcon(rutaRecurso);
            Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(
                    destino.getWidth(), destino.getHeight(), Image.SCALE_SMOOTH);
            destino.setIcon(new ImageIcon(imagenEscalada));
        } else {
            destino.setText("Sin imagen");
        }
    }

    private void limpiarCamposIngreso() {
        campoUsuario.setText("");
        campoContrasena.setText("");
        campoUsuario.requestFocus();
    }

    private void procesarIngreso() {
        String identificadorIngresado = campoUsuario.getText().trim();
        String contrasenaIngresada = new String(campoContrasena.getPassword());

        if (identificadorIngresado.isEmpty() || contrasenaIngresada.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Debe ingresar su usuario y contraseña.",
                    "Error",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        Usuario usuarioEncontrado = buscarUsuarioPorIdentificadorONombre(identificadorIngresado);

        if (usuarioEncontrado == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "El usuario no existe por favor dirijase a la biblioteca 5to nivel para que procedan a crear su usuario.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            ); //[cite: 4, 19]
            return;
        }

        if (!usuarioEncontrado.getContrasena().equals(contrasenaIngresada)) {
            JOptionPane.showMessageDialog(
                    this,
                    "El usuario y la contraseña no coinciden, por favor revise nuevamente sus datos.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            ); //[cite: 3, 19]
            return;
        }

        sistemaBiblioteca.setUsuarioEnSesion(usuarioEncontrado);
        ventanaPrincipal.actualizarEstadoSesion();
        dispose();

        if ("admin".equalsIgnoreCase(usuarioEncontrado.getRol())) {
            JOptionPane.showMessageDialog(
                    ventanaPrincipal,
                    "Ingreso correcto como Administrador.",
                    "Acceso",
                    JOptionPane.INFORMATION_MESSAGE
            ); //[cite: 6, 19]
        } else {
            JOptionPane.showMessageDialog(
                    ventanaPrincipal,
                    "Ingreso correcto como " + usuarioEncontrado.getRol() + ".",
                    "Acceso",
                    JOptionPane.INFORMATION_MESSAGE
            ); //[cite: 6, 14, 19]
        }
    }

    private Usuario buscarUsuarioPorIdentificadorONombre(String textoBuscado) {
        Usuario[] usuariosRegistrados = sistemaBiblioteca.getUsuariosRegistrados();
        int cantidadUsuarios = sistemaBiblioteca.getCantidadUsuarios();

        for (int indice = 0; indice < cantidadUsuarios; indice++) {
            Usuario usuarioActual = usuariosRegistrados[indice];
            if (usuarioActual != null) {
                boolean coincideIdentificador = usuarioActual.getIdentificador().equals(textoBuscado);
                boolean coincideNombreUsuario = usuarioActual.getNombreUsuario().equals(textoBuscado);
                if (coincideIdentificador || coincideNombreUsuario) {
                    return usuarioActual;
                }
            }
        }
        return null;
    }
}